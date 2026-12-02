package com.fashionaicommerce.backend.presentation.payload;

import java.math.BigDecimal;

public record CreateProductRequest(String name, BigDecimal price) {
}
