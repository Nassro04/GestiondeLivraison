package com.delivery.orders.controller;

import com.delivery.orders.entity.Package;
import com.delivery.orders.service.IPackageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/packages")
@RequiredArgsConstructor
@Tag(name = "Packages", description = "Gestion des colis")
public class PackageController {

    private final IPackageService packageService;

    @PostMapping
    @Operation(summary = "Créer un nouveau colis")
    public ResponseEntity<Package> createPackage(@Valid @RequestBody Package pkg) {
        Package createdPackage = packageService.createPackage(pkg);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPackage);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un colis par ID")
    public ResponseEntity<Package> getPackageById(@PathVariable Long id) {
        Package pkg = packageService.getPackageById(id);
        return ResponseEntity.ok(pkg);
    }

    @GetMapping("/tracking/{trackingCode}")
    @Operation(summary = "Récupérer un colis par code de suivi")
    public ResponseEntity<Package> getPackageByTrackingCode(@PathVariable String trackingCode) {
        Package pkg = packageService.getPackageByTrackingCode(trackingCode);
        return ResponseEntity.ok(pkg);
    }

    @GetMapping
    @Operation(summary = "Récupérer tous les colis")
    public ResponseEntity<List<Package>> getAllPackages() {
        List<Package> packages = packageService.getAllPackages();
        return ResponseEntity.ok(packages);
    }

    @GetMapping("/order/{orderId}")
    @Operation(summary = "Récupérer les colis d'une commande")
    public ResponseEntity<List<Package>> getPackagesByOrder(@PathVariable Long orderId) {
        List<Package> packages = packageService.getPackagesByOrderId(orderId);
        return ResponseEntity.ok(packages);
    }

    @GetMapping("/fragile")
    @Operation(summary = "Récupérer les colis fragiles")
    public ResponseEntity<List<Package>> getFragilePackages() {
        List<Package> packages = packageService.getFragilePackages();
        return ResponseEntity.ok(packages);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un colis")
    public ResponseEntity<Package> updatePackage(@PathVariable Long id, @RequestBody Package pkg) {
        Package updatedPackage = packageService.updatePackage(id, pkg);
        return ResponseEntity.ok(updatedPackage);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un colis")
    public ResponseEntity<Void> deletePackage(@PathVariable Long id) {
        packageService.deletePackage(id);
        return ResponseEntity.noContent().build();
    }
}
