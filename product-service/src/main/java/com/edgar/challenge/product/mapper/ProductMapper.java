package com.edgar.challenge.product.mapper;

import com.edgar.challenge.product.model.dto.ProductResponse;
import com.edgar.challenge.product.model.entity.Product;
import org.springframework.stereotype.Component;
@Component
public class ProductMapper {
    public ProductResponse toResponse(Product product) {
        return new ProductResponse(
                product.id(),
                product.name(),
                product.price(),
                product.stock(),
                product.stock() < 5 // Lógica de negocio: bajo stock si es menor a 5
        );
    }

    public Product toEntity(ProductResponse dto) {
        return new Product(
                dto.id(),
                dto.name(),
                dto.price(),
                dto.stock()
        );
    }
}
