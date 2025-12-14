package com.delivery.orders.dto;

import lombok.Data;

@Data
public class DeliveryCreateDTO {
    private Long orderId;
    private Long deliveryPersonId;
}
