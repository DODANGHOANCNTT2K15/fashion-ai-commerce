package com.fashionaicommerce.backend.domain.entity;

import com.fashionaicommerce.backend.domain.enums.ProductError;
import com.fashionaicommerce.backend.domain.exception.InvalidProductException;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

public record Product(UUID id, String name, BigDecimal price) {
    private static final int MAX_NAME_LENGTH = 120;
    private static final int PRICE_SCALE = 2;
    private static final BigDecimal MAX_PRICE = new BigDecimal("9999999999.99");

    public Product {
        Objects.requireNonNull(id);
        if (name == null || name.isBlank() || name.strip().length() > MAX_NAME_LENGTH) {
            throw new InvalidProductException(ProductError.INVALID_NAME);
        }
        if (price == null || price.signum() < 0 || price.compareTo(MAX_PRICE) > 0
                || price.stripTrailingZeros().scale() > PRICE_SCALE) {
            throw new InvalidProductException(ProductError.INVALID_PRICE);
        }
        name = name.strip();
        price = price.setScale(PRICE_SCALE);
    }
}
