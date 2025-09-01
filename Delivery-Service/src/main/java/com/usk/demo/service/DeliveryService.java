package com.usk.demo.service;

import com.usk.demo.entity.Delivery;
import com.usk.demo.entity.OrderPlacedEvent;
import com.usk.demo.repository.DeliveryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;

import java.io.IOException;

public class DeliveryService {
    @Autowired
    private DeliveryRepository deliveryRepository;

    @KafkaListener(topics = "order-event")
    public void consume(OrderPlacedEvent event) throws IOException{

        System.out.println(event.getOrderId());
        System.out.println(event.getDeliveryAddress());
        System.out.println(event.getContactNo());

        Delivery delivery = new Delivery(
                event.getOrderId(),
                event.getDeliveryAddress(),
                event.getContactNo()
        );
        deliveryRepository.save(delivery);
    }
}
