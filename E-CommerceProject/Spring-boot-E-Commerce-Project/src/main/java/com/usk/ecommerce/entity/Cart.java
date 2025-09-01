package com.usk.ecommerce.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;


import java.util.ArrayList;
import java.util.List;

@Document
public class Cart {
    @Id
    private String  id;

    @DBRef
    private User user;

    @DBRef
    private List<CartItem> cartItems = new ArrayList<>();


    public Cart() {
    }

    public Cart(User user) {
        this.user = user;
    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<CartItem> getCartItems() {
        return cartItems;
    }

    public void setCartItems(List<CartItem> cartItems) {
        this.cartItems = cartItems;
    }
    public void addCartItem(CartItem item){
        this.cartItems.add(item);
        item.setCart(this);
    }
    public void removeCartItem(CartItem item){
        this.cartItems.remove(item);
        item.setCart(null);
    }
    @Override
    public String toString() {
        return "Cart{" +
                "id=" + id +
                ", user=" + user +
                ", cartItems=" + cartItems +
                '}';
    }
}
