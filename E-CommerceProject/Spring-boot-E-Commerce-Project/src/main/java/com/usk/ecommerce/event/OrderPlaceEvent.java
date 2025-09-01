package com.usk.ecommerce.event;



import java.io.Serializable;


public class OrderPlaceEvent implements Serializable {
    private String orderId;
    private String deliveryAddress;
    private String deliveryContactNo;

    public OrderPlaceEvent() {
    }

    public OrderPlaceEvent(String orderId, String deliveryAddress, String deliveryContactNo) {
        this.orderId = orderId;
        this.deliveryAddress = deliveryAddress;
        this.deliveryContactNo = deliveryContactNo;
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

    public String getDeliveryContactNo() {
        return deliveryContactNo;
    }

    public void setDeliveryContactNo(String deliveryContactNo) {
        this.deliveryContactNo = deliveryContactNo;
    }
}
