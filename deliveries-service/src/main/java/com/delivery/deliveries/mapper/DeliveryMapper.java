package com.delivery.deliveries.mapper;

import com.delivery.deliveries.dto.DeliveryCreateDTO;
import com.delivery.deliveries.dto.DeliveryResponseDTO;
import com.delivery.deliveries.entity.Delivery;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DeliveryMapper {
    @org.mapstruct.Mapping(target = "id", ignore = true)
    @org.mapstruct.Mapping(target = "packageId", ignore = true)
    @org.mapstruct.Mapping(target = "driver", ignore = true)
    @org.mapstruct.Mapping(target = "vehicle", ignore = true)
    @org.mapstruct.Mapping(target = "route", ignore = true)
    @org.mapstruct.Mapping(target = "scheduledDate", ignore = true)
    @org.mapstruct.Mapping(target = "actualDeliveryDate", ignore = true)
    @org.mapstruct.Mapping(target = "status", ignore = true)
    @org.mapstruct.Mapping(target = "priority", ignore = true)
    @org.mapstruct.Mapping(target = "notes", ignore = true)
    @org.mapstruct.Mapping(target = "attemptCount", ignore = true)
    @org.mapstruct.Mapping(target = "createdAt", ignore = true)
    @org.mapstruct.Mapping(target = "updatedAt", ignore = true)
    Delivery toEntity(DeliveryCreateDTO dto);

    @org.mapstruct.Mapping(target = "orderId", source = "packageId")
    @org.mapstruct.Mapping(target = "driver", source = "driver")
    @org.mapstruct.Mapping(target = "pickupTime", ignore = true)
    @org.mapstruct.Mapping(target = "deliveryTime", source = "actualDeliveryDate")
    @org.mapstruct.Mapping(target = "address", ignore = true) // No address in Entity
    DeliveryResponseDTO toDto(Delivery entity);

    @org.mapstruct.Mapping(target = "status", source = "status")
    com.delivery.deliveries.dto.DriverResponseDTO toDriverDto(com.delivery.deliveries.entity.Driver driver);
}
