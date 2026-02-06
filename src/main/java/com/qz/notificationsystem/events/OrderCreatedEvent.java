package com.qz.notificationsystem.events;

/**
 * @author Harsh
 */
public class OrderCreatedEvent {
    private final NotificationChannel channel;
    private final String orderId;

    public OrderCreatedEvent(String orderId, NotificationChannel channel) {
        this.channel = channel;
        this.orderId = orderId;
    }

    public String getOrderId() {
        return orderId;
    }

    public NotificationChannel getChannel() {
        return channel;
    }
}
