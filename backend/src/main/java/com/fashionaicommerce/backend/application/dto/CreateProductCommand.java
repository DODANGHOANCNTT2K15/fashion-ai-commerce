package com.fashionaicommerce.backend.application.dto;

import java.math.BigDecimal;

public record CreateProductCommand(String name, BigDecimal price) {
}
