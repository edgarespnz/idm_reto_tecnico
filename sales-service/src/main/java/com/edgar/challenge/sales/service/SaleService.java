package com.edgar.challenge.sales.service;

import com.edgar.challenge.sales.model.dto.SaleRequest;
import com.edgar.challenge.sales.model.dto.SaleResponse;
import com.edgar.challenge.sales.model.entity.Sale;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface SaleService {
    Mono<SaleResponse> createSale(SaleRequest request);
    Flux<SaleResponse> getAllSales();
}
