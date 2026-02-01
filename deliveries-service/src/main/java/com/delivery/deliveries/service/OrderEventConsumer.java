package com.delivery.deliveries.service;

import com.delivery.deliveries.dto.DeliveryCreateDTO;
import com.delivery.deliveries.event.OrderCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderEventConsumer {

    private final IDeliveryService deliveryService;

    @KafkaListener(topics = "orders-topic", groupId = "deliveries-group")
    public void consumeOrderCreatedEvent(OrderCreatedEvent event) {
        log.info("Received OrderCreatedEvent for order: {}", event.getOrderNumber());

        try {
            DeliveryCreateDTO deliveryDto = new DeliveryCreateDTO();
            deliveryDto.setOrderId(event.getOrderId());
            // Since this is auto-creation, we might not have a driver yet.
            // Ensure createDelivery handles null deliveryPersonId or assigns a
            // default/pending one.

            deliveryService.createDelivery(deliveryDto);
            log.info("Auto-created delivery for order: {}", event.getOrderNumber());
        } catch (Exception e) {
            log.error("Error processing OrderCreatedEvent for order: {}", event.getOrderNumber(), e);
        }
    }
}
