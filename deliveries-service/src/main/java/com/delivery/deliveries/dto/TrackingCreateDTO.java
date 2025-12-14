package com.delivery.deliveries.dto;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Builder
public class TrackingCreateDTO {
    private Long orderId;
    private String status;
    private String location;
}
