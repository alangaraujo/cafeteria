package com.cafeteria.service;

import com.cafeteria.domain.Order;
import com.cafeteria.domain.OrderRepository;
import com.cafeteria.event.OrderDeliveredEvent;
import com.cafeteria.event.OrderPaidEvent;
import com.cafeteria.event.OrderPreparingEvent;
import com.cafeteria.event.OrderReadyEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class BaristaService {

    private static final Logger log = LoggerFactory.getLogger(BaristaService.class);
    private static final String DEFAULT_BARISTA = "Barista-01";

    private final OrderRepository orderRepository;
    private final ApplicationEventPublisher eventPublisher;

    public BaristaService(OrderRepository orderRepository, ApplicationEventPublisher eventPublisher) {
        this.orderRepository = orderRepository;
        this.eventPublisher = eventPublisher;
    }

    @EventListener
    @org.springframework.core.annotation.Order(2)
    public void prepareAndDeliver(OrderPaidEvent event) {
        Order order = orderRepository.findById(event.orderId())
                .orElseThrow(() -> new IllegalStateException("Order not found: " + event.orderId()));

        log.info("[Barista] Iniciando preparo: orderId={} item={}", event.orderId(), event.item());
        eventPublisher.publishEvent(new OrderPreparingEvent(
                event.orderId(),
                DEFAULT_BARISTA,
                Instant.now()
        ));

        log.info("[Barista] Pedido pronto: orderId={} item={}", event.orderId(), event.item());
        eventPublisher.publishEvent(new OrderReadyEvent(
                event.orderId(),
                event.item(),
                Instant.now()
        ));

        log.info("[Barista] Entregando pedido para {}: orderId={}", order.getCustomerName(), event.orderId());
        eventPublisher.publishEvent(new OrderDeliveredEvent(
                event.orderId(),
                order.getCustomerName(),
                Instant.now()
        ));
    }
}
