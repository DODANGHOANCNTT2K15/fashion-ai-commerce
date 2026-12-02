package com.fashionaicommerce.backend.presentation;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ProductHttpTest {

    @LocalServerPort
    private int port;

    private final HttpClient client = HttpClient.newHttpClient();

    @Test
    void createsProductAndReadsItBackThroughJpa() throws Exception {
        var created = postProduct("""
                {"name":"Áo khoác","price":159000}
                """, "vi");
        assertEquals(201, created.statusCode());

        String id = JsonPath.read(created.body(), "$.id");
        var location = created.headers().firstValue("Location").orElseThrow();
        assertEquals("/api/products/" + id, location);

        var read = getProduct(location, "vi");
        assertEquals(200, read.statusCode());
        assertEquals(id, JsonPath.read(read.body(), "$.id"));
        assertEquals("Áo khoác", JsonPath.read(read.body(), "$.name"));
    }

    @Test
    void returnsLocalizedValidationError() throws Exception {
        var response = postProduct("""
                {"name":"  ","price":159000}
                """, "vi");

        assertEquals(400, response.statusCode());
        assertEquals("product.invalid-name", JsonPath.read(response.body(), "$.code"));
        assertEquals("Nhập tên sản phẩm từ 1 đến 120 ký tự.", JsonPath.read(response.body(), "$.message"));
    }

    @Test
    void returnsNotFoundForMissingProduct() throws Exception {
        var id = UUID.randomUUID();
        var response = getProduct("/api/products/" + id, "en");

        assertEquals(404, response.statusCode());
        assertEquals("product.not-found", JsonPath.read(response.body(), "$.code"));
        assertEquals("Product " + id + " was not found.", JsonPath.read(response.body(), "$.message"));
    }

    @Test
    void returnsBadRequestForMalformedBodyAndId() throws Exception {
        var invalidBody = postProduct("{", "vi");
        var invalidId = getProduct("/api/products/not-a-uuid", "vi");

        assertEquals(400, invalidBody.statusCode());
        assertEquals("request.invalid-body", JsonPath.read(invalidBody.body(), "$.code"));
        assertEquals(400, invalidId.statusCode());
        assertEquals("request.invalid-parameter", JsonPath.read(invalidId.body(), "$.code"));
    }

    private HttpResponse<String> postProduct(String body, String language) throws Exception {
        var request = request("/api/products", language)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();
        return client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    private HttpResponse<String> getProduct(String path, String language) throws Exception {
        var request = request(path, language).GET().build();
        return client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    private HttpRequest.Builder request(String path, String language) {
        return HttpRequest.newBuilder(URI.create("http://127.0.0.1:" + port + path))
                .timeout(Duration.ofSeconds(10))
                .header("Accept-Language", language);
    }
}
