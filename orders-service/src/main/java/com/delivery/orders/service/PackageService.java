package com.delivery.orders.service;

import com.delivery.orders.entity.Package;
import com.delivery.orders.repository.PackageRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class PackageService implements IPackageService {

    private final PackageRepository packageRepository;

    public Package createPackage(Package pkg) {
        if (pkg.getTrackingCode() == null || pkg.getTrackingCode().isEmpty()) {
            pkg.setTrackingCode(generateTrackingCode());
        }
        log.info("Creating new package with tracking code: {}", pkg.getTrackingCode());
        return packageRepository.save(pkg);
    }

    @Transactional(readOnly = true)
    public Package getPackageById(Long id) {
        return packageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Colis non trouvé avec l'ID: " + id));
    }

    @Transactional(readOnly = true)
    public Package getPackageByTrackingCode(String trackingCode) {
        return packageRepository.findByTrackingCode(trackingCode)
                .orElseThrow(() -> new RuntimeException("Colis non trouvé avec le code: " + trackingCode));
    }

    @Transactional(readOnly = true)
    public List<Package> getAllPackages() {
        return packageRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Package> getPackagesByOrderId(Long orderId) {
        return packageRepository.findByOrderId(orderId);
    }

    @Transactional(readOnly = true)
    public List<Package> getFragilePackages() {
        return packageRepository.findByFragileTrue();
    }

    public Package updatePackage(Long id, Package packageDetails) {
        Package pkg = getPackageById(id);

        if (packageDetails.getDescription() != null) {
            pkg.setDescription(packageDetails.getDescription());
        }
        if (packageDetails.getDeclaredValue() != null) {
            pkg.setDeclaredValue(packageDetails.getDeclaredValue());
        }
        if (packageDetails.getFragile() != null) {
            pkg.setFragile(packageDetails.getFragile());
        }
        if (packageDetails.getRequiresSignature() != null) {
            pkg.setRequiresSignature(packageDetails.getRequiresSignature());
        }

        log.info("Updating package: {}", pkg.getTrackingCode());
        return packageRepository.save(pkg);
    }

    public void deletePackage(Long id) {
        Package pkg = getPackageById(id);
        log.info("Deleting package: {}", pkg.getTrackingCode());
        packageRepository.delete(pkg);
    }

    private String generateTrackingCode() {
        return "PKG-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
