package com.fashionaicommerce.backend.infrastructure.config;

import com.fashionaicommerce.backend.application.service.ProductService;
import com.fashionaicommerce.backend.domain.repository.ProductRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
class ProductUseCaseConfiguration {

    @Bean
    ProductService productService(ProductRepository products) {
        return new ProductService(products);
    }
}
