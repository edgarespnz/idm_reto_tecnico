package com.edgar.challenge.sales.repository;

import com.edgar.challenge.sales.model.entity.Sale;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface SaleRepository extends ReactiveCrudRepository<Sale, Long> {

}