package com.edgar.challenge.product.service;

import com.edgar.challenge.product.exception.ResourceNotFoundException;
import com.edgar.challenge.product.mapper.ProductMapper;
import com.edgar.challenge.product.model.dto.ProductResponse;
import com.edgar.challenge.product.model.entity.Product;
import com.edgar.challenge.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{
    private final ProductRepository repository;
    private final ProductMapper mapper;

    @Override
    public Flux<ProductResponse> findAll() {
        return repository.findAll()
                .map(mapper::toResponse);
    }

    @Override
    public Mono<ProductResponse> findById(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Producto no encontrado con ID: " + id)));
    }

    @Override
    public Mono<ProductResponse> save(Product product) {
        return Mono.justOrEmpty(product)
                .filter(p -> p.price() > 0)
                .flatMap(repository::save)
                .map(mapper::toResponse)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("El producto no es válido o el precio es menor a 0")));
    }

    @Override
    public Mono<ProductResponse> reduceStock(Long id, Integer quantity) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Producto no encontrado")))
                .flatMap(product -> {
                    if (product.stock() < quantity) {
                        return Mono.error(new IllegalArgumentException("Stock insuficiente"));
                    }
                    if(quantity <= 0){
                        return Mono.error(new IllegalArgumentException("La cantidad a reducir debe ser positiva y mayor que 0"));
                    }
                    Product updatedProduct = new Product(
                            product.id(),
                            product.name(),
                            product.price(),
                            product.stock() - quantity
                    );
                    return repository.save(updatedProduct);
                })
                .map(mapper::toResponse);
    }
    @Override
    public Mono<Void> delete(Long id) {
        return repository.deleteById(id);
    }
}
