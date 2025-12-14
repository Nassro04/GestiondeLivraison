package com.delivery.deliveries.dto;

import lombok.Data;

@Data
public class DriverResponseDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String status;
}
