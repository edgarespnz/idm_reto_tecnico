package com.edgar.challenge.sales.controller;

import com.edgar.challenge.sales.model.dto.SaleRequest;
import com.edgar.challenge.sales.model.dto.SaleResponse;
import com.edgar.challenge.sales.model.entity.Sale;
import com.edgar.challenge.sales.service.SaleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/sales")
@RequiredArgsConstructor
public class SaleController {
    private final SaleService saleService;
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<SaleResponse> create(@RequestBody SaleRequest request) {
        return saleService.createSale(request);
    }

    @GetMapping
    public Flux<SaleResponse> getAll() {
        return saleService.getAllSales();
    }
}
