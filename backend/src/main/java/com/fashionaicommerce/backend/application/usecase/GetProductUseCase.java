package com.fashionaicommerce.backend.application.usecase;

import com.fashionaicommerce.backend.application.dto.ProductDetails;

import java.util.UUID;

public interface GetProductUseCase {

    ProductDetails getById(UUID id);
}
