package com.delivery.orders.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderCreateDTO {
    @NotBlank(message = "Order number is required")
    private String orderNumber;

    @NotBlank(message = "Sender name is required")
    private String senderName;

    @NotBlank(message = "Sender address is required")
    private String senderAddress;

    @NotBlank(message = "Sender email is required")
    private String senderEmail;

    @NotBlank(message = "Sender phone is required")
    private String senderPhone;

    @NotBlank(message = "Recipient name is required")
    private String recipientName;

    @NotBlank(message = "Recipient address is required")
    private String recipientAddress;

    @NotBlank(message = "Recipient email is required")
    private String recipientEmail;

    @NotBlank(message = "Recipient phone is required")
    private String recipientPhone;

    @NotNull(message = "Weight is required")
    @Min(value = 0, message = "Weight must be positive")
    private BigDecimal weight;
}
