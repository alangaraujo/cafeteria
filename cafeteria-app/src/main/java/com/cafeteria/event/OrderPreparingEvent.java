package com.cafeteria.event;

import java.time.Instant;
import java.util.UUID;

public record OrderPreparingEvent(
        UUID orderId,
        String baristaName,
        Instant occurredAt
) {
}
