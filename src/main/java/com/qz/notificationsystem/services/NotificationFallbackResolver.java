package com.qz.notificationsystem.services;

import com.qz.notificationsystem.events.NotificationChannel;
import org.springframework.stereotype.Component;

/**
 * @author Harsh
 */

@Component
public class NotificationFallbackResolver {
    public NotificationChannel fallbackFor(NotificationChannel failedChannel) {
        return switch (failedChannel) {
            case FCM -> NotificationChannel.SMS;
            case SMS -> NotificationChannel.EMAIL;
            case EMAIL -> null; // no fallback
        };
    }
}
