package com.edgar.challenge.sales.exception;

import com.edgar.challenge.sales.model.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InsufficientStockException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Mono<ErrorResponse> handleStock(InsufficientStockException ex) {
        return Mono.just(new ErrorResponse(
                ex.getMessage(),
                "STOCK_ERROR",
                LocalDateTime.now()
        ));
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Mono<ErrorResponse> handleAll(Exception ex) {
        return Mono.just(new ErrorResponse(
                ex.getMessage(),
                "INTERNAL_SERVER_ERROR",
                LocalDateTime.now()
        ));
    }
}