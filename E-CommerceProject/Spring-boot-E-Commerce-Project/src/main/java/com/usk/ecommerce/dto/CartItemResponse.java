package com.usk.ecommerce.dto;

public class CartItemResponse {
    private String cartItemId;
    private String productId;
    private String productName;
    private Double price;
    private Double priceAtAddTime;
    private int quantity;
    private Double subTotal;

    public CartItemResponse() {
    }

    public CartItemResponse(String cartItemId, String productId, String productName, Double price, Double priceAtAddTime, int quantity, Double subTotal) {
        this.cartItemId = cartItemId;
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.priceAtAddTime = priceAtAddTime;
        this.quantity = quantity;
        this.subTotal = subTotal;
    }



    public String getCartItemId() {
        return cartItemId;
    }

    public void setCartItemId(String cartItemId) {
        this.cartItemId = cartItemId;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Double getPriceAtAddTime() {
        return priceAtAddTime;
    }

    public void setPriceAtAddTime(Double priceAtAddTime) {
        this.priceAtAddTime = priceAtAddTime;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Double getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(Double subTotal) {
        this.subTotal = subTotal;
    }
}
