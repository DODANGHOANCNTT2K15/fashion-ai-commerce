package com.fashionaicommerce.backend.infrastructure.persistence.entity;

import com.fashionaicommerce.backend.domain.entity.Product;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "products")
public class ProductJpaEntity {

    @Id
    private UUID id;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    protected ProductJpaEntity() {
    }

    private ProductJpaEntity(UUID id, String name, BigDecimal price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public static ProductJpaEntity from(Product product) {
        return new ProductJpaEntity(product.id(), product.name(), product.price());
    }

    public Product toDomain() {
        return new Product(id, name, price);
    }
}
