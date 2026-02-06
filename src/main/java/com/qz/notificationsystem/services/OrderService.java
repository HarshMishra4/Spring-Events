package com.qz.notificationsystem.services;

import com.qz.notificationsystem.events.NotificationChannel;
import com.qz.notificationsystem.events.OrderCreatedEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

/**
 * @author Harsh
 */

@Service
public class OrderService {

    private final ApplicationEventPublisher publisher;

    public OrderService(ApplicationEventPublisher publisher) {
        this.publisher = publisher;
    }

    public void createOrder(String orderId) {
        System.out.println("Order created : " + orderId);
        publisher.publishEvent(new OrderCreatedEvent(orderId, NotificationChannel.FCM));
    }
}
