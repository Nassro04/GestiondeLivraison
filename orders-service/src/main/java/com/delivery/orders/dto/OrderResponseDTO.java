package com.delivery.orders.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class OrderResponseDTO {
    private Long id;
    private String orderNumber;
    private String senderName;
    private String senderAddress;
    private String recipientName;
    private String recipientAddress;
    private BigDecimal weight;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
