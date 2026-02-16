package com.edgar.challenge.product.model.dto;

public record ProductResponse(
        Long id,
        String name,
        Double price,
        Integer stock,
        boolean isLowStock
) {}