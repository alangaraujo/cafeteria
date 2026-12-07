package com.cafeteria.domain;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class Order {

    private final UUID id;
    private final String customerName;
    private final String item;
    private final BigDecimal amount;
    private OrderStatus status;
    private final List<String> history = new ArrayList<>();

    public Order(UUID id, String customerName, String item, BigDecimal amount) {
        this.id = id;
        this.customerName = customerName;
        this.item = item;
        this.amount = amount;
        this.status = OrderStatus.PLACED;
    }

    public UUID getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getItem() {
        return item;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public List<String> getHistory() {
        return Collections.unmodifiableList(history);
    }

    public synchronized void recordTransition(OrderStatus nextStatus, String eventName, Instant occurredAt) {
        this.status = nextStatus;
        this.history.add(eventName + "@" + occurredAt);
    }
}
