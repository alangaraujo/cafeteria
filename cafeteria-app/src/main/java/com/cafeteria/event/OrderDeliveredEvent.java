package com.cafeteria.event;

import java.time.Instant;
import java.util.UUID;

public record OrderDeliveredEvent(
        UUID orderId,
        String customerName,
        Instant occurredAt
) {
}
