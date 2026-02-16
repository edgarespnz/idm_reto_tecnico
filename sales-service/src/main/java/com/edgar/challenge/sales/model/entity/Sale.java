package com.edgar.challenge.sales.model.entity;

import lombok.Builder;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("SALES")
public record Sale(
        @Id Long id,
        Long productId,
        Integer quantity,
        Double totalAmount
) {}