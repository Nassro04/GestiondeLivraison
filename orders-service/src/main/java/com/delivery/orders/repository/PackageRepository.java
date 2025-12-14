package com.delivery.orders.repository;

import com.delivery.orders.entity.Package;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PackageRepository extends JpaRepository<Package, Long> {

    Optional<Package> findByTrackingCode(String trackingCode);

    List<Package> findByOrderId(Long orderId);

    List<Package> findByType(Package.PackageType type);

    List<Package> findByFragileTrue();

    List<Package> findByRequiresSignatureTrue();
}
