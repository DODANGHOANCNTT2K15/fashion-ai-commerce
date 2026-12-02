package com.fashionaicommerce.backend.domain.exception;

import com.fashionaicommerce.backend.domain.enums.ProductError;

public class InvalidProductException extends RuntimeException {

    private final ProductError reason;

    public InvalidProductException(ProductError reason) {
        super(reason.name());
        this.reason = reason;
    }

    public ProductError reason() {
        return reason;
    }
}
