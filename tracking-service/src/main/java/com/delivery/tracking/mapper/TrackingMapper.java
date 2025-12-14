package com.delivery.tracking.mapper;

import com.delivery.tracking.dto.TrackingCreateDTO;
import com.delivery.tracking.dto.TrackingResponseDTO;
import com.delivery.tracking.entity.Status;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TrackingMapper {
    @org.mapstruct.Mapping(target = "packageId", source = "orderId")
    @org.mapstruct.Mapping(target = "id", ignore = true)
    @org.mapstruct.Mapping(target = "description", ignore = true)
    @org.mapstruct.Mapping(target = "timestamp", ignore = true)
    Status toEntity(TrackingCreateDTO dto);

    @org.mapstruct.Mapping(target = "orderId", source = "packageId")
    @org.mapstruct.Mapping(target = "description", source = "description")
    @org.mapstruct.Mapping(target = "timestamp", source = "timestamp")
    TrackingResponseDTO toDto(Status entity);
}
