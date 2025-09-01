package com.usk.demo.entity;

public class OrderPlacedEvent {
    private String orderId;
    private String deliveryAddress;
    private String contactNo;

    public OrderPlacedEvent() {
    }

    public OrderPlacedEvent(String orderId, String deliveryAddress, String contactNo) {
        this.orderId = orderId;
        this.deliveryAddress = deliveryAddress;
        this.contactNo = contactNo;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public String getContactNo() {
        return contactNo;
    }

    public void setContactNo(String contactNo) {
        this.contactNo = contactNo;
    }
}
