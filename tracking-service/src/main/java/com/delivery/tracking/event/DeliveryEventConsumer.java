package com.delivery.tracking.event;

import com.delivery.tracking.dto.TrackingCreateDTO;
import com.delivery.tracking.service.StatusService;
import com.delivery.tracking.entity.Status;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class DeliveryEventConsumer {

    private final StatusService statusService;

    @KafkaListener(topics = "delivery-events", groupId = "tracking-group")
    public void consume(DeliveryEvent event) {
        log.info("Received delivery event: {}", event);

        try {
            TrackingCreateDTO trackingDTO = TrackingCreateDTO.builder()
                    .orderId(event.getPackageId()) // Mapped to packageId
                    .status(Status.StatusType.valueOf(event.getStatus()))
                    .location("Updated via Kafka")
                    .build();

            statusService.createStatus(trackingDTO);
            log.info("Successfully updated tracking status for package: {}", event.getPackageId());
        } catch (Exception e) {
            log.error("Failed to process delivery event", e);
        }
    }
}
