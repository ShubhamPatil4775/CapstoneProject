package com.usk.ecommerce.service;

import com.usk.ecommerce.dto.AddToCartRequest;
import com.usk.ecommerce.dto.CartResponse;
import com.usk.ecommerce.entity.Cart;
import com.usk.ecommerce.entity.CartItem;

public interface CartService {
    Cart getOrCreateCart(String userId);
    CartItem addProductToCart(String userId, AddToCartRequest request);
    CartResponse getCartDetails(String userId);
    CartItem updateCartItemQuantity(String userId, String cartItemId, int quantity);
    void removeProductFromCart(String userId, String cartItemId);
    void clearCart(String userID);

}
