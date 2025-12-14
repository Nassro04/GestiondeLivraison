package com.delivery.deliveries.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryEvent {
    private Long deliveryId;
    private Long packageId;
    private String status;
    private LocalDateTime timestamp;
}
