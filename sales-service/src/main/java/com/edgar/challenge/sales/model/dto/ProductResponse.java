package com.edgar.challenge.sales.model.dto;

public record ProductResponse(
        Long id,
        String name,
        Double price,
        Integer stock,
        boolean isLowStock
) {}