package com.qz.notificationsystem.listeners;

import com.qz.notificationsystem.events.OrderCreatedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;

/**
 * @author Harsh
 */
@Component
public class LogOrderListener {

    @EventListener
    public void handleOrderCreatedAndLog(OrderCreatedEvent orderCreatedEvent) {
        System.out.println("Logging for Order : " + orderCreatedEvent.getOrderId() + " | " + OffsetDateTime.now());
    }
    
}
