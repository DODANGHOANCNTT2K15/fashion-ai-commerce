package com.fashionaicommerce.backend.presentation.controller;

import com.fashionaicommerce.backend.application.dto.CreateProductCommand;
import com.fashionaicommerce.backend.application.usecase.CreateProductUseCase;
import com.fashionaicommerce.backend.application.usecase.GetProductUseCase;
import com.fashionaicommerce.backend.presentation.payload.CreateProductRequest;
import com.fashionaicommerce.backend.presentation.payload.ProductResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping(ProductController.PATH)
class ProductController {

    static final String PATH = "/api/products";

    private final CreateProductUseCase createProduct;
    private final GetProductUseCase getProduct;

    ProductController(CreateProductUseCase createProduct, GetProductUseCase getProduct) {
        this.createProduct = createProduct;
        this.getProduct = getProduct;
    }

    @PostMapping
    ResponseEntity<ProductResponse> create(@RequestBody CreateProductRequest request) {
        var command = new CreateProductCommand(request.name(), request.price());
        var response = ProductResponse.from(createProduct.create(command));
        return ResponseEntity.created(URI.create(PATH + "/" + response.id())).body(response);
    }

    @GetMapping("/{id}")
    ProductResponse getById(@PathVariable UUID id) {
        return ProductResponse.from(getProduct.getById(id));
    }
}
