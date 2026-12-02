package com.fashionaicommerce.backend.domain.repository;

import com.fashionaicommerce.backend.domain.entity.Product;

import java.util.Optional;
import java.util.UUID;

public interface ProductRepository {

    void save(Product product);

    Optional<Product> findById(UUID id);
}
