package com.delivery.tracking.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.delivery.tracking.entity.Status;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TrackingCreateDTO {
    @NotNull(message = "Order ID is required")
    private Long orderId;

    @NotNull(message = "Status is required")
    private Status.StatusType status;

    private String location;
}
