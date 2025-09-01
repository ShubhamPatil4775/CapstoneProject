package com.usk.ecommerce.exception;

public class AccountNumberRequiredException extends RuntimeException{
    public AccountNumberRequiredException(String msg){
        super(msg);
    }
}
