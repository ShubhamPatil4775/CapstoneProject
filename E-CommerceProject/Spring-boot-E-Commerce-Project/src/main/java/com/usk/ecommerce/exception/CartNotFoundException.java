package com.usk.ecommerce.exception;

public class CartNotFoundException extends RuntimeException {
    public CartNotFoundException(String msg){
        super(msg);
    }
}
