package com.delivery.deliveries.repository;

import com.delivery.deliveries.entity.Delivery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface DeliveryRepository extends JpaRepository<Delivery, Long> {

    Optional<Delivery> findByPackageId(Long packageId);

    List<Delivery> findByStatus(Delivery.DeliveryStatus status);

    List<Delivery> findByDriverId(Long driverId);

    List<Delivery> findByVehicleId(Long vehicleId);

    List<Delivery> findByRouteId(Long routeId);

    List<Delivery> findByPriority(Delivery.DeliveryPriority priority);

    List<Delivery> findByScheduledDateBetween(LocalDateTime start, LocalDateTime end);
}
