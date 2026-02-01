package com.delivery.tracking.service;

import com.delivery.tracking.event.OrderCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderEventConsumer {

    // private final IStatusService statusService; // Uncomment if you want to
    // create initial status

    @KafkaListener(topics = "orders-topic", groupId = "tracking-group")
    public void consumeOrderCreatedEvent(OrderCreatedEvent event) {
        log.info("Tracking Service received OrderCreatedEvent for order: {}", event.getOrderNumber());
        // Logic to initialize tracking history can go here
        // e.g. statusService.createInitialStatus(event.getOrderId(), "ORDER_PLACED");
    }
}
