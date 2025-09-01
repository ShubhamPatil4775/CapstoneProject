package com.usk.ecommerce.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;



@Document(collection = "cart_items")
public class CartItem {

    @Id
    private String id;

    @DBRef
    private Cart cart;

    @DBRef
    private Product product;

    private int quantity;

    private double priceAtAddToCart;


    public CartItem() {
    }

    public CartItem(Cart cart, Product product, int quantity, double priceAtAddToCart) {
        this.cart = cart;
        this.product = product;
        this.quantity = quantity;
        this.priceAtAddToCart = priceAtAddToCart;
    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Cart getCart() {
        return cart;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPriceAtAddToCart() {
        return priceAtAddToCart;
    }

    public void setPriceAtAddToCart(double priceAtAddToCart) {
        this.priceAtAddToCart = priceAtAddToCart;
    }

    @Override
    public String toString() {
        return "CartItem{" +
                "id=" + id +
                ", cart=" + cart +
                ", product=" + product +
                ", quantity=" + quantity +
                ", priceAtAddToCart=" + priceAtAddToCart +
                '}';
    }


}
