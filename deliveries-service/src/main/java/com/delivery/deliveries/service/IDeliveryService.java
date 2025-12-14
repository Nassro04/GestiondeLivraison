package com.delivery.deliveries.service;

import com.delivery.deliveries.dto.DeliveryCreateDTO;
import com.delivery.deliveries.dto.DeliveryResponseDTO;
import com.delivery.deliveries.dto.DeliveryStatsDTO;
import com.delivery.deliveries.entity.Delivery;
import java.util.List;

public interface IDeliveryService {
    DeliveryResponseDTO createDelivery(DeliveryCreateDTO deliveryCreateDTO);

    DeliveryResponseDTO getDeliveryById(Long id);

    List<DeliveryResponseDTO> getAllDeliveries();

    List<DeliveryResponseDTO> getDeliveriesByStatus(Delivery.DeliveryStatus status);

    List<DeliveryResponseDTO> getDeliveriesByDriver(Long driverId);

    List<DeliveryResponseDTO> getDeliveriesByRoute(Long routeId);

    DeliveryResponseDTO updateDelivery(Long id, Delivery deliveryDetails);

    DeliveryResponseDTO updateDeliveryStatus(Long id, Delivery.DeliveryStatus newStatus);

    DeliveryResponseDTO markAsDelivered(Long id);

    DeliveryStatsDTO getStats();

    void deleteDelivery(Long id);
}
