package com.edgar.challenge.sales.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record SaleRequest(
        @NotBlank
        Long productId,
        @Min(value = 1, message = "La cantidad debe ser mayor a 0")
        Integer quantity
) {}