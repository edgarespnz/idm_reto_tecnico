package com.edgar.challenge.sales.service;

import com.edgar.challenge.sales.exception.InsufficientStockException;
import com.edgar.challenge.sales.mapper.SaleMapper;
import com.edgar.challenge.sales.model.dto.ErrorResponse;
import com.edgar.challenge.sales.model.dto.ProductResponse;
import com.edgar.challenge.sales.model.dto.SaleRequest;
import com.edgar.challenge.sales.model.dto.SaleResponse;
import com.edgar.challenge.sales.model.entity.Sale;
import com.edgar.challenge.sales.repository.SaleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class SaleServiceImpl implements SaleService{
    private final WebClient productWebClient;
    private final SaleRepository saleRepository;
    private final SaleMapper saleMapper;

    @Override
    public Mono<SaleResponse> createSale(SaleRequest request) {
        return productWebClient.patch()
                .uri("/{id}/reduce-stock?quantity={q}", request.productId(), request.quantity())
                .retrieve()
                .onStatus(HttpStatusCode::isError, clientResponse ->
                        clientResponse.bodyToMono(Map.class)
                                .flatMap(errorMap -> {
                                    String msg = errorMap.get("message").toString();
                                    return Mono.error(new InsufficientStockException(msg));
                                })
                )
                .bodyToMono(ProductResponse.class)
                .flatMap(product -> {
                    Double total = product.price() * request.quantity();
                    Sale newSale = new Sale(null, product.id(), request.quantity(), total);
                    return saleRepository.save(newSale);
                })
                .map(saleMapper::toResponse);
    }

    @Override
    public Flux<SaleResponse> getAllSales() {
        return saleRepository.findAll()
                .map(saleMapper::toResponse);
    }
}
