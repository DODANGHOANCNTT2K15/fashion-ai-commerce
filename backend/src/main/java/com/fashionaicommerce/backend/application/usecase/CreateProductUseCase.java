package com.fashionaicommerce.backend.application.usecase;

import com.fashionaicommerce.backend.application.dto.CreateProductCommand;
import com.fashionaicommerce.backend.application.dto.ProductDetails;

public interface CreateProductUseCase {

    ProductDetails create(CreateProductCommand command);
}
