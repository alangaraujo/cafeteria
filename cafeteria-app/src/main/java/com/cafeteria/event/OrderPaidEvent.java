package com.cafeteria.event;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record OrderPaidEvent(
        UUID orderId,
        String item,
        BigDecimal amount,
        Instant occurredAt
) {
}
