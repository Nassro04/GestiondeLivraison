package com.delivery.orders.mapper;

import com.delivery.orders.dto.OrderCreateDTO;
import com.delivery.orders.dto.OrderResponseDTO;
import com.delivery.orders.entity.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    Order toEntity(OrderCreateDTO dto);

    @Mapping(target = "senderName", source = "sender.name")
    @Mapping(target = "senderAddress", source = "sender.address")
    @Mapping(target = "recipientName", source = "recipient.name")
    @Mapping(target = "recipientAddress", source = "recipient.address")
    @Mapping(target = "weight", expression = "java(entity.getPackages() != null && !entity.getPackages().isEmpty() ? entity.getPackages().get(0).getWeight() : null)")
    OrderResponseDTO toDto(Order entity);
}
