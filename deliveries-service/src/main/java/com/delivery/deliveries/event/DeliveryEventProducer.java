package com.delivery.deliveries.event;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class DeliveryEventProducer {

    private final KafkaTemplate<String, DeliveryEvent> kafkaTemplate;
    private static final String TOPIC = "delivery-events";

    public void sendDeliveryEvent(DeliveryEvent event) {
        log.info("Sending delivery event to topic {}: {}", TOPIC, event);
        kafkaTemplate.send(TOPIC, event);
    }
}
