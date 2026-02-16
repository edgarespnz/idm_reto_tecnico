package com.edgar.challenge.sales.exception;

public class InsufficientStockException extends RuntimeException{
    public InsufficientStockException(String message){
        super (message);
    }
}
