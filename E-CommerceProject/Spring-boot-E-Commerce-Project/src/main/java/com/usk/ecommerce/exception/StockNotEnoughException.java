package com.usk.ecommerce.exception;

import java.net.Socket;

public class StockNotEnoughException extends RuntimeException{
    public StockNotEnoughException(String msg){
        super(msg);
    }
}
