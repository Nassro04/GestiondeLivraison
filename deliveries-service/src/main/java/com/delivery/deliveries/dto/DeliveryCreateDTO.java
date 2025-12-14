package com.delivery.deliveries.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DeliveryCreateDTO {
    @NotNull(message = "Order ID is required")
    private Long orderId;

    @NotNull(message = "Delivery person ID is required")
    private Long deliveryPersonId;
}
