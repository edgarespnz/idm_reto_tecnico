package com.edgar.challenge.sales.model.dto;

import java.time.LocalDateTime;

public record SaleResponse(
        Long id,
        Long productId,
        Integer quantity,
        Double totalAmount,
        String message,
        LocalDateTime createdAt
) {
    public SaleResponse {
        if(createdAt == null){
            createdAt = LocalDateTime.now();
        }
    }
}
