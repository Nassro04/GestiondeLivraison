package com.delivery.deliveries.service;

import com.delivery.deliveries.dto.DeliveryCreateDTO;
import com.delivery.deliveries.dto.DeliveryResponseDTO;
import com.delivery.deliveries.entity.Delivery;
import com.delivery.deliveries.mapper.DeliveryMapper;
import com.delivery.deliveries.repository.DeliveryRepository;
import com.delivery.deliveries.repository.DriverRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.delivery.deliveries.event.DeliveryEvent;
import com.delivery.deliveries.event.DeliveryEventProducer;
import lombok.RequiredArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class DeliveryService implements IDeliveryService {

    private static final Logger log = LoggerFactory.getLogger(DeliveryService.class);

    private final DeliveryRepository deliveryRepository;
    private final DeliveryMapper deliveryMapper;
    private final DriverRepository driverRepository;
    private final com.delivery.deliveries.client.TrackingClient trackingClient;
    private final DeliveryEventProducer deliveryEventProducer;

    public DeliveryService(DeliveryRepository deliveryRepository, DeliveryMapper deliveryMapper,
            DriverRepository driverRepository, com.delivery.deliveries.client.TrackingClient trackingClient,
            DeliveryEventProducer deliveryEventProducer) {
        this.deliveryRepository = deliveryRepository;
        this.deliveryMapper = deliveryMapper;
        this.driverRepository = driverRepository;
        this.trackingClient = trackingClient;
        this.deliveryEventProducer = deliveryEventProducer;
    }

    public DeliveryResponseDTO createDelivery(DeliveryCreateDTO deliveryCreateDTO) {
        log.info("Creating new delivery for order: {}", deliveryCreateDTO.getOrderId());
        Delivery delivery = deliveryMapper.toEntity(deliveryCreateDTO);

        // Manual mapping for fields ignored by Mapper or needing Entity lookup
        delivery.setPackageId(deliveryCreateDTO.getOrderId());
        delivery.setStatus(Delivery.DeliveryStatus.PENDING); // Or ASSIGNED since we have a driver?

        if (deliveryCreateDTO.getDeliveryPersonId() != null) {
            com.delivery.deliveries.entity.Driver driver = driverRepository
                    .findById(deliveryCreateDTO.getDeliveryPersonId())
                    .orElseThrow(() -> new RuntimeException(
                            "Driver not found with ID: " + deliveryCreateDTO.getDeliveryPersonId()));
            delivery.setDriver(driver);
            delivery.setStatus(Delivery.DeliveryStatus.ASSIGNED); // Set status to ASSIGNED if driver exists
        }

        Delivery saved = deliveryRepository.save(delivery);

        // Notify Tracking
        notifyTracking(saved, "Delivery created and assigned", "Warehouse");

        return deliveryMapper.toDto(saved);
    }

    @Transactional(readOnly = true)
    public DeliveryResponseDTO getDeliveryById(Long id) {
        Delivery delivery = deliveryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livraison non trouvée avec l'ID: " + id));
        return deliveryMapper.toDto(delivery);
    }

    @Transactional(readOnly = true)
    public List<DeliveryResponseDTO> getAllDeliveries() {
        return deliveryRepository.findAll().stream()
                .map(deliveryMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<DeliveryResponseDTO> getDeliveriesByStatus(Delivery.DeliveryStatus status) {
        return deliveryRepository.findByStatus(status).stream()
                .map(deliveryMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<DeliveryResponseDTO> getDeliveriesByDriver(Long driverId) {
        return deliveryRepository.findByDriverId(driverId).stream()
                .map(deliveryMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<DeliveryResponseDTO> getDeliveriesByRoute(Long routeId) {
        return deliveryRepository.findByRouteId(routeId).stream()
                .map(deliveryMapper::toDto)
                .toList();
    }

    public DeliveryResponseDTO updateDelivery(Long id, Delivery deliveryDetails) {
        Delivery delivery = deliveryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livraison non trouvée avec l'ID: " + id));

        if (deliveryDetails.getDriver() != null) {
            delivery.setDriver(deliveryDetails.getDriver());
        }
        if (deliveryDetails.getVehicle() != null) {
            delivery.setVehicle(deliveryDetails.getVehicle());
        }
        if (deliveryDetails.getRoute() != null) {
            delivery.setRoute(deliveryDetails.getRoute());
        }
        if (deliveryDetails.getScheduledDate() != null) {
            delivery.setScheduledDate(deliveryDetails.getScheduledDate());
        }
        if (deliveryDetails.getNotes() != null) {
            delivery.setNotes(deliveryDetails.getNotes());
        }

        log.info("Updating delivery: {}", id);
        Delivery saved = deliveryRepository.save(delivery);
        return deliveryMapper.toDto(saved);
    }

    public DeliveryResponseDTO updateDeliveryStatus(Long id, Delivery.DeliveryStatus newStatus) {
        Delivery delivery = deliveryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livraison non trouvée avec l'ID: " + id));
        Delivery.DeliveryStatus oldStatus = delivery.getStatus();
        delivery.setStatus(newStatus);

        log.info("Delivery {} status changed from {} to {}", id, oldStatus, newStatus);
        Delivery updated = deliveryRepository.save(delivery);

        notifyTracking(updated, "Status update: " + newStatus, "In Transit");

        return deliveryMapper.toDto(updated);
    }

    public DeliveryResponseDTO markAsDelivered(Long id) {
        Delivery delivery = deliveryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livraison non trouvée avec l'ID: " + id));
        delivery.setStatus(Delivery.DeliveryStatus.DELIVERED);
        delivery.setActualDeliveryDate(LocalDateTime.now());

        log.info("Delivery {} marked as delivered", id);
        Delivery updated = deliveryRepository.save(delivery);

        notifyTracking(updated, "Package delivered", "Customer Address");

        return deliveryMapper.toDto(updated);
    }

    @Transactional(readOnly = true)
    public com.delivery.deliveries.dto.DeliveryStatsDTO getStats() {
        long total = deliveryRepository.count();
        long delivered = deliveryRepository.findByStatus(Delivery.DeliveryStatus.DELIVERED).size();
        long pending = deliveryRepository.findByStatus(Delivery.DeliveryStatus.PENDING).size() +
                deliveryRepository.findByStatus(Delivery.DeliveryStatus.IN_TRANSIT).size() +
                deliveryRepository.findByStatus(Delivery.DeliveryStatus.ASSIGNED).size();
        long failed = deliveryRepository.findByStatus(Delivery.DeliveryStatus.FAILED).size();

        return com.delivery.deliveries.dto.DeliveryStatsDTO.builder()
                .total(total)
                .delivered(delivered)
                .pending(pending)
                .failed(failed)
                .build();
    }

    public void deleteDelivery(Long id) {
        Delivery delivery = deliveryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livraison non trouvée avec l'ID: " + id));
        log.info("Deleting delivery: {}", id);
        deliveryRepository.delete(delivery);
    }

    private void notifyTracking(Delivery delivery, String description, String location) {
        try {
            com.delivery.deliveries.dto.TrackingCreateDTO trackingDTO = com.delivery.deliveries.dto.TrackingCreateDTO
                    .builder()
                    .orderId(delivery.getPackageId()) // We assume packageId maps to orderId contextually
                    .status(mapToTrackingStatus(delivery.getStatus()))
                    .location(location)
                    .build();

            trackingClient.createStatus(trackingDTO);

            // Send Kafka Event
            DeliveryEvent event = new DeliveryEvent(
                    delivery.getId(),
                    delivery.getPackageId(),
                    mapToTrackingStatus(delivery.getStatus()),
                    LocalDateTime.now());
            deliveryEventProducer.sendDeliveryEvent(event);
        } catch (Exception e) {
            log.error("Failed to update tracking service", e);
        }
    }

    private String mapToTrackingStatus(Delivery.DeliveryStatus status) {
        switch (status) {
            case PENDING:
                return "CREATED";
            case ASSIGNED:
                return "PICKED_UP";
            case IN_TRANSIT:
                return "IN_TRANSIT";
            case OUT_FOR_DELIVERY:
                return "OUT_FOR_DELIVERY";
            case DELIVERED:
                return "DELIVERED";
            case FAILED:
                return "EXCEPTION";
            case RETURNED:
                return "RETURNED_TO_SENDER";
            default:
                return "IN_TRANSIT";
        }
    }
}
