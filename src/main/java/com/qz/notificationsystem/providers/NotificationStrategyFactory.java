package com.qz.notificationsystem.providers;

import com.qz.notificationsystem.events.NotificationChannel;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @author Harsh
 */

@Component
public class NotificationStrategyFactory {

    private final Map<NotificationChannel, NotificationStrategy> strategies;

    public NotificationStrategyFactory(List<NotificationStrategy> strategyList) {
        this.strategies = strategyList.stream()
                .collect(Collectors.toMap(
                        NotificationStrategy::getChannel,
                        Function.identity()
                ));
    }

    public NotificationStrategy getStrategy(NotificationChannel channel) {
        return Optional.ofNullable(strategies.get(channel))
                .orElseThrow(() -> new IllegalArgumentException("No strategy for channel " + channel));
    }
}
