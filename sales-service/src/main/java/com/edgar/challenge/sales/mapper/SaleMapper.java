package com.edgar.challenge.sales.mapper;

import com.edgar.challenge.sales.model.dto.SaleResponse;
import com.edgar.challenge.sales.model.entity.Sale;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class SaleMapper {

    public SaleResponse toResponse(Sale sale) {
        return new SaleResponse(
                sale.id(),
                sale.productId(),
                sale.quantity(),
                sale.totalAmount(),
                "Operación exitosa",
                LocalDateTime.now()
        );
    }

    public Sale toEntity(SaleResponse dto) {
        return new Sale (
                dto.id(),
                dto.productId(),
                dto.quantity(),
                dto.totalAmount()
        );
    }
}