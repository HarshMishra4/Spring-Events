package com.qz.notificationsystem.providers;

import com.qz.notificationsystem.events.NotificationChannel;
import org.springframework.stereotype.Component;

/**
 * @author Harsh
 */

@Component
public class EmailNotificationStrategy implements NotificationStrategy {
    @Override
    public NotificationChannel getChannel() {
        return NotificationChannel.EMAIL;
    }

    @Override
    public void send(String message) {
        System.out.println("📧 Sending EMAIL notification: " + message);
    }
}
