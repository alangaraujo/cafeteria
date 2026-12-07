package com.cafeteria.service;

import com.cafeteria.domain.Order;
import com.cafeteria.domain.OrderRepository;
import com.cafeteria.domain.OrderStatus;
import com.cafeteria.event.OrderDeliveredEvent;
import com.cafeteria.event.OrderPaidEvent;
import com.cafeteria.event.OrderPlacedEvent;
import com.cafeteria.event.OrderPreparingEvent;
import com.cafeteria.event.OrderReadyEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
public class OrderTracker {

    private static final Logger log = LoggerFactory.getLogger(OrderTracker.class);

    private final OrderRepository orderRepository;

    public OrderTracker(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @EventListener
    @org.springframework.core.annotation.Order(1)
    public void onPlaced(OrderPlacedEvent event) {
        record(event.orderId(), OrderStatus.PLACED, "OrderPlacedEvent", event.occurredAt());
    }

    @EventListener
    @org.springframework.core.annotation.Order(1)
    public void onPaid(OrderPaidEvent event) {
        record(event.orderId(), OrderStatus.PAID, "OrderPaidEvent", event.occurredAt());
    }

    @EventListener
    @org.springframework.core.annotation.Order(1)
    public void onPreparing(OrderPreparingEvent event) {
        record(event.orderId(), OrderStatus.PREPARING, "OrderPreparingEvent", event.occurredAt());
    }

    @EventListener
    @org.springframework.core.annotation.Order(1)
    public void onReady(OrderReadyEvent event) {
        record(event.orderId(), OrderStatus.READY, "OrderReadyEvent", event.occurredAt());
    }

    @EventListener
    @org.springframework.core.annotation.Order(1)
    public void onDelivered(OrderDeliveredEvent event) {
        record(event.orderId(), OrderStatus.DELIVERED, "OrderDeliveredEvent", event.occurredAt());
    }

    private void record(UUID orderId, OrderStatus status, String eventName, Instant occurredAt) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalStateException("Order not found: " + orderId));
        order.recordTransition(status, eventName, occurredAt);
        log.info("[Tracker] orderId={} status={} event={}", orderId, status, eventName);
    }
}
