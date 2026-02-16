package com.edgar.challenge.product.repository;

import com.edgar.challenge.product.model.entity.Product;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface ProductRepository extends ReactiveCrudRepository<Product, Long> {
    Flux<Product> findByStockLessThan(Integer stockLimit);
}
