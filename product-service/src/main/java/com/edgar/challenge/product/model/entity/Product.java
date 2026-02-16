package com.edgar.challenge.product.model.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("PRODUCTS")
public record Product(
        @Id Long id,
        String name,
        Double price,
        Integer stock
) {}