package com.qz.notificationsystem.providers;

import com.qz.notificationsystem.events.NotificationChannel;
import com.qz.notificationsystem.exceptions.NotificationException;
import org.springframework.stereotype.Component;

/**
 * @author Harsh
 */

@Component
public class FCMNotificationStrategy implements NotificationStrategy {
    @Override
    public NotificationChannel getChannel() {
        return NotificationChannel.FCM;
    }

    @Override
    public void send(String message) {
        System.out.println("🔥 Sending FCM notification: " + message);
        // simulate failure
        throw new NotificationException("FCM service unavailable");
    }
}
