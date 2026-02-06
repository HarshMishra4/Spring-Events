package com.qz.notificationsystem.providers;

import com.qz.notificationsystem.events.NotificationChannel;
import org.springframework.stereotype.Component;

/**
 * @author Harsh
 */

@Component
public class SMSNotificationStrategy implements NotificationStrategy {
    @Override
    public NotificationChannel getChannel() {
        return NotificationChannel.SMS;
    }

    @Override
    public void send(String message) {
        System.out.println("📱 Sending SMS notification: " + message);
    }
}
