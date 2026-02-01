package com.delivery.orders.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderStatsDTO {
    private long total;
    private long delivered;
    private long pending;
    private long failed;
}
