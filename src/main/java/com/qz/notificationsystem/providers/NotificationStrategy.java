package com.qz.notificationsystem.providers;

import com.qz.notificationsystem.events.NotificationChannel;
import com.qz.notificationsystem.exceptions.NotificationException;

/**
 * @author Harsh
 */
public interface NotificationStrategy {
    NotificationChannel getChannel();
    void send(String message) throws NotificationException;
}
