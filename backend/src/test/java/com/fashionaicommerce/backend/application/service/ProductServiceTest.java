package com.fashionaicommerce.backend.application.service;

import com.fashionaicommerce.backend.application.dto.CreateProductCommand;
import com.fashionaicommerce.backend.domain.entity.Product;
import com.fashionaicommerce.backend.domain.enums.ProductError;
import com.fashionaicommerce.backend.domain.exception.InvalidProductException;
import com.fashionaicommerce.backend.domain.exception.ProductNotFoundException;
import com.fashionaicommerce.backend.domain.repository.ProductRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ProductServiceTest {

    private final InMemoryProductRepository products = new InMemoryProductRepository();
    private final ProductService service = new ProductService(products);

    @Test
    void createsAndReadsProduct() {
        var created = service.create(new CreateProductCommand("  Áo khoác  ", new BigDecimal("129000")));

        assertEquals("Áo khoác", created.name());
        assertEquals(new BigDecimal("129000.00"), created.price());
        assertEquals(created, service.getById(created.id()));
    }

    @Test
    void rejectsPriceWithMoreThanTwoDecimalPlaces() {
        var command = new CreateProductCommand("Áo khoác", new BigDecimal("1.001"));

        var exception = assertThrows(InvalidProductException.class, () -> service.create(command));

        assertEquals(ProductError.INVALID_PRICE, exception.reason());
        assertTrue(products.data.isEmpty());
    }

    @Test
    void reportsIdWhenProductDoesNotExist() {
        var id = UUID.randomUUID();
        var exception = assertThrows(ProductNotFoundException.class, () -> service.getById(id));

        assertEquals(id, exception.productId());
    }

    private static class InMemoryProductRepository implements ProductRepository {

        private final Map<UUID, Product> data = new HashMap<>();

        @Override
        public void save(Product product) {
            data.put(product.id(), product);
        }

        @Override
        public Optional<Product> findById(UUID id) {
            return Optional.ofNullable(data.get(id));
        }
    }
}
