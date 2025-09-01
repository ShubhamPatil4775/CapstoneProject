package com.usk.ecommerce.exception;

import com.usk.ecommerce.dto.OrderResponse;

public class OrderNotFoundException extends RuntimeException{
    public OrderNotFoundException(String msg){
        super(msg);
    }
}
