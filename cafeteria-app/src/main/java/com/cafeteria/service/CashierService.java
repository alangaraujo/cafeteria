package com.cafeteria.service;

import com.cafeteria.domain.Order;
import com.cafeteria.domain.OrderRepository;
import com.cafeteria.event.OrderPaidEvent;
import com.cafeteria.event.OrderPlacedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Service
public class CashierService {

    private static final Logger log = LoggerFactory.getLogger(CashierService.class);

    private final OrderRepository orderRepository;
    private final ApplicationEventPublisher eventPublisher;

    public CashierService(OrderRepository orderRepository, ApplicationEventPublisher eventPublisher) {
        this.orderRepository = orderRepository;
        this.eventPublisher = eventPublisher;
    }

    public Order placeOrder(String customerName, String item, BigDecimal amount) {
        Order order = new Order(UUID.randomUUID(), customerName, item, amount);
        orderRepository.save(order);

        log.info("[Cashier] Pedido recebido: orderId={} customer={} item={}", order.getId(), customerName, item);
        eventPublisher.publishEvent(new OrderPlacedEvent(
                order.getId(),
                customerName,
                item,
                amount,
                Instant.now()
        ));
        return order;
    }

    @EventListener
    @org.springframework.core.annotation.Order(2)
    public void processPayment(OrderPlacedEvent event) {
        log.info("[Cashier] Pagamento aprovado: orderId={} amount={}", event.orderId(), event.amount());
        eventPublisher.publishEvent(new OrderPaidEvent(
                event.orderId(),
                event.item(),
                event.amount(),
                Instant.now()
        ));
    }
}
