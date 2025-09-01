package com.usk.ecommerce.controller;

import com.usk.ecommerce.dto.AddToCartRequest;
import com.usk.ecommerce.dto.CartResponse;
import com.usk.ecommerce.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v3/{userId}/cart")
public class CartController {
    @Autowired
    private CartService cartService;

    @PostMapping("/item")
    public ResponseEntity<?> addProductToCart(@PathVariable String userId, @RequestBody AddToCartRequest request){
          cartService.addProductToCart(userId,request);
        return new ResponseEntity<>("product added successfully", HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<CartResponse> getCartDetails(@PathVariable String userId){
        return new ResponseEntity<>(cartService.getCartDetails(userId),HttpStatus.OK);
    }

    @PutMapping("/items/{cartItemId}")
    public ResponseEntity<?> updateCartItemQuantity(@PathVariable String userId, @PathVariable String cartItemId, @RequestParam int quantity){
        cartService.updateCartItemQuantity(userId,cartItemId,quantity);
        return new ResponseEntity<>("updated the cartItem",HttpStatus.OK);
    }

    @DeleteMapping("/items/{cartItemId}")
    public ResponseEntity<?> removeProductFromCart(@PathVariable String userId,@PathVariable String cartItemId){
        cartService.removeProductFromCart(userId,cartItemId);
        return new ResponseEntity<>("Successfully deleted",HttpStatus.OK);
    }

    @DeleteMapping
    public ResponseEntity<String> clearCart(@PathVariable String userId){
        cartService.clearCart(userId);
        return new ResponseEntity<>("Successfully cleared the cart",HttpStatus.OK);
    }
}
