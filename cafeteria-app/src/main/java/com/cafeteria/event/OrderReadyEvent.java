package com.cafeteria.event;

import java.time.Instant;
import java.util.UUID;

public record OrderReadyEvent(
        UUID orderId,
        String item,
        Instant occurredAt
) {
}
