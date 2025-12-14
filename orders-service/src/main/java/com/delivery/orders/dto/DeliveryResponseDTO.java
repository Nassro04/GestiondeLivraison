package com.delivery.orders.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class DeliveryResponseDTO {
    private Long id;
    private Long orderId;
    private Long deliveryPersonId;
    private String status;
    private LocalDateTime pickupTime;
    private LocalDateTime deliveryTime;
}
