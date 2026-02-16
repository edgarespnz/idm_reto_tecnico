package com.edgar.challenge.product.service;

import com.edgar.challenge.product.model.dto.ProductResponse;
import com.edgar.challenge.product.model.entity.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductService {
    Flux<ProductResponse> findAll();
    Mono<ProductResponse> findById(Long id);
    Mono<ProductResponse> save(Product product);
    Mono<Void> delete(Long id);
    Mono<ProductResponse> reduceStock(Long id, Integer quantity);
}
