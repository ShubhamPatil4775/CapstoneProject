package com.usk.ecommerce.service;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.usk.ecommerce.dto.OrderResponse;
import com.usk.ecommerce.dto.PlaceOrderRequest;

import java.util.List;

public interface OrderService {
    OrderResponse placeOrder(String userId, PlaceOrderRequest request) throws JsonProcessingException;
    List<OrderResponse> getOrderByUserId(String userId);
    OrderResponse getOrderById(String userId, String orderId);
}
