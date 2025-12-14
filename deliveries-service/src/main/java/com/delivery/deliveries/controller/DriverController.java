package com.delivery.deliveries.controller;

import com.delivery.deliveries.entity.Driver;
import com.delivery.deliveries.service.IDriverService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/drivers")
@RequiredArgsConstructor
@Tag(name = "Drivers", description = "Gestion des chauffeurs")
public class DriverController {

    private final IDriverService driverService;

    @PostMapping
    @Operation(summary = "Créer un nouveau chauffeur")
    public ResponseEntity<Driver> createDriver(@Valid @RequestBody Driver driver) {
        return ResponseEntity.status(HttpStatus.CREATED).body(driverService.createDriver(driver));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un chauffeur par ID")
    public ResponseEntity<Driver> getDriverById(@PathVariable Long id) {
        return ResponseEntity.ok(driverService.getDriverById(id));
    }

    @GetMapping
    @Operation(summary = "Récupérer tous les chauffeurs")
    public ResponseEntity<List<com.delivery.deliveries.dto.DriverResponseDTO>> getAllDrivers() {
        return ResponseEntity.ok(driverService.getAllDrivers());
    }

    @GetMapping("/available")
    @Operation(summary = "Récupérer les chauffeurs disponibles")
    public ResponseEntity<List<com.delivery.deliveries.dto.DriverResponseDTO>> getAvailableDrivers() {
        return ResponseEntity.ok(driverService.getAvailableDrivers());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un chauffeur")
    public ResponseEntity<Driver> updateDriver(@PathVariable Long id, @Valid @RequestBody Driver driver) {
        return ResponseEntity.ok(driverService.updateDriver(id, driver));
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "Mettre à jour le statut d'un chauffeur")
    public ResponseEntity<Driver> updateDriverStatus(@PathVariable Long id, @RequestParam Driver.DriverStatus status) {
        return ResponseEntity.ok(driverService.updateDriverStatus(id, status));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un chauffeur")
    public ResponseEntity<Void> deleteDriver(@PathVariable Long id) {
        driverService.deleteDriver(id);
        return ResponseEntity.noContent().build();
    }
}
