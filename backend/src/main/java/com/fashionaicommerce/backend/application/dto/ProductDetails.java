package com.fashionaicommerce.backend.application.dto;

import com.fashionaicommerce.backend.domain.entity.Product;

import java.math.BigDecimal;
import java.util.UUID;

public record ProductDetails(UUID id, String name, BigDecimal price) {

    public static ProductDetails from(Product product) {
        return new ProductDetails(product.id(), product.name(), product.price());
    }
}
