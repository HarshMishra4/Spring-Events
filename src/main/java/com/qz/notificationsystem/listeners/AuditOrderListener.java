package com.qz.notificationsystem.listeners;

import com.qz.notificationsystem.events.OrderCreatedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;

/**
 * @author Harsh
 */
@Component
public class AuditOrderListener {

    @EventListener
    public void handleOrderCreatedAndAuditTrace(OrderCreatedEvent orderCreatedEvent) {
        System.out.println("Audit Tracing for Order : " + orderCreatedEvent.getOrderId() + " | " + OffsetDateTime.now());
    }
    
}
