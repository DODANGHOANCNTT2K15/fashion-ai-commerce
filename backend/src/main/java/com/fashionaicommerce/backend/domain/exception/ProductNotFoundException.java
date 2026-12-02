package com.fashionaicommerce.backend.domain.exception;

import java.util.UUID;

public class ProductNotFoundException extends RuntimeException {

    private final UUID productId;

    public ProductNotFoundException(UUID productId) {
        this.productId = productId;
    }

    public UUID productId() {
        return productId;
    }
}
