package com.fashionaicommerce.backend.application.service;

import com.fashionaicommerce.backend.application.dto.CreateProductCommand;
import com.fashionaicommerce.backend.application.dto.ProductDetails;
import com.fashionaicommerce.backend.application.usecase.CreateProductUseCase;
import com.fashionaicommerce.backend.application.usecase.GetProductUseCase;
import com.fashionaicommerce.backend.domain.entity.Product;
import com.fashionaicommerce.backend.domain.exception.ProductNotFoundException;
import com.fashionaicommerce.backend.domain.repository.ProductRepository;

import java.util.UUID;

public class ProductService implements CreateProductUseCase, GetProductUseCase {

    private final ProductRepository products;

    public ProductService(ProductRepository products) {
        this.products = products;
    }

    @Override
    public ProductDetails create(CreateProductCommand command) {
        Product product = new Product(UUID.randomUUID(), command.name(), command.price());
        products.save(product);
        return ProductDetails.from(product);
    }

    @Override
    public ProductDetails getById(UUID id) {
        return products.findById(id)
                .map(ProductDetails::from)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }
}
