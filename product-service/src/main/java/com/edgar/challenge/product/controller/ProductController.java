package com.edgar.challenge.product.controller;

import com.edgar.challenge.product.model.dto.ProductResponse;
import com.edgar.challenge.product.model.entity.Product;
import com.edgar.challenge.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;
    @GetMapping
    public Flux<ProductResponse> getAllProducts() {
        return productService.findAll();
    }

    @GetMapping("/{id}")
    public Mono<ProductResponse> getProductById(@PathVariable Long id) {
        return productService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<ProductResponse> createProduct(@RequestBody Product product) {
        return productService.save(product);
    }

    @PatchMapping("/{id}/reduce-stock")
    public Mono<ProductResponse> reduceStock(
            @PathVariable Long id,
            @RequestParam Integer quantity
    ){
        return productService.reduceStock(id,quantity);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deleteProduct(@PathVariable Long id) {
        return productService.delete(id);
    }
}
