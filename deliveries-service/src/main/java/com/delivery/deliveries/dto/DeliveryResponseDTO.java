package com.delivery.deliveries.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class DeliveryResponseDTO {
    private Long id;
    private Long orderId;
    private DriverResponseDTO driver;
    private String status;
    private LocalDateTime scheduledDate;
    private LocalDateTime actualDeliveryDate;
    private LocalDateTime pickupTime;
    private LocalDateTime deliveryTime;
    private String notes;
    private String address; // Placeholder if we can map it, otherwise null
}
