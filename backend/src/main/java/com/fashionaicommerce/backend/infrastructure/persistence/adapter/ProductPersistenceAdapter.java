package com.fashionaicommerce.backend.infrastructure.persistence.adapter;

import com.fashionaicommerce.backend.domain.entity.Product;
import com.fashionaicommerce.backend.domain.repository.ProductRepository;
import com.fashionaicommerce.backend.infrastructure.persistence.entity.ProductJpaEntity;
import com.fashionaicommerce.backend.infrastructure.persistence.repository.SpringDataProductRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
class ProductPersistenceAdapter implements ProductRepository {

    private final SpringDataProductRepository products;

    ProductPersistenceAdapter(SpringDataProductRepository products) {
        this.products = products;
    }

    @Override
    public void save(Product product) {
        products.save(ProductJpaEntity.from(product));
    }

    @Override
    public Optional<Product> findById(UUID id) {
        return products.findById(id).map(ProductJpaEntity::toDomain);
    }
}
