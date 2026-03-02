package com.shivam.ordersystem.exception;

public class OutOfStockException extends RuntimeException{

    public OutOfStockException(Long productId){
        super("Product with id "+productId+" is Out Of Stock");
    }

}
