package com.delivery.batch.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryPerformanceReport {

    private LocalDate reportDate;
    private Long totalDeliveries;
    private Long successfulDeliveries;
    private Long failedDeliveries;
    private Long pendingDeliveries;
    private Double successRate;
    private Double averageDeliveryTime;
    private Long totalAttempts;
}
