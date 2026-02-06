package com.qz.notificationsystem.listeners;

import com.qz.notificationsystem.events.NotificationChannel;
import com.qz.notificationsystem.events.OrderCreatedEvent;
import com.qz.notificationsystem.exceptions.NotificationException;
import com.qz.notificationsystem.providers.NotificationStrategy;
import com.qz.notificationsystem.providers.NotificationStrategyFactory;
import com.qz.notificationsystem.services.NotificationFallbackResolver;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

/**
 * @author Harsh
 */
@Component
public class NotificationListener {
    private final NotificationStrategyFactory factory;
    private final NotificationFallbackResolver fallbackResolver;

    public NotificationListener(NotificationStrategyFactory factory, NotificationFallbackResolver fallbackResolver) {
        this.factory = factory;
        this.fallbackResolver = fallbackResolver;
    }

    @Async
    @EventListener
    public void handle(OrderCreatedEvent event) {
        NotificationStrategy strategy = factory.getStrategy(event.getChannel());
        try {
            strategy.send(event.getOrderId());
        } catch (NotificationException e) {
            NotificationChannel fallbackChannel = fallbackResolver.fallbackFor(event.getChannel());
            notificationFallback(event, fallbackChannel);
        }
    }

    private void notificationFallback(OrderCreatedEvent event, NotificationChannel fallbackChannel) {
        if (fallbackChannel != null) {
            System.out.println("➡️ Falling back to " + fallbackChannel);
            factory.getStrategy(fallbackChannel).send(event.getOrderId());
        } else {
            System.out.println("🚨 No fallback available for " + event.getChannel());
        }
    }
}
