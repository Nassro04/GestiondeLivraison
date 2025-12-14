package com.delivery.deliveries.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DeliveryStatsDTO {
    private long total;
    private long delivered;
    private long pending;
    private long failed;
}
