package com.fashionaicommerce.backend.presentation.payload;

import com.fashionaicommerce.backend.application.dto.ProductDetails;

import java.math.BigDecimal;
import java.util.UUID;

public record ProductResponse(UUID id, String name, BigDecimal price) {

    public static ProductResponse from(ProductDetails details) {
        return new ProductResponse(details.id(), details.name(), details.price());
    }
}
