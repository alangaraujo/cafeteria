package com.cafeteria.event;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record OrderPlacedEvent(
        UUID orderId,
        String customerName,
        String item,
        BigDecimal amount,
        Instant occurredAt
) {
}
