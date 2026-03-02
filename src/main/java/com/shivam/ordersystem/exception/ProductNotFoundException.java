package com.shivam.ordersystem.exception;

public class ProductNotFoundException extends RuntimeException{

    public ProductNotFoundException(Long productId){
        super("Prduct with id "+productId+" not found");
    }
}
