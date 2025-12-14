package com.delivery.tracking.controller;

import com.delivery.tracking.dto.TrackingCreateDTO;
import com.delivery.tracking.dto.TrackingResponseDTO;
import com.delivery.tracking.entity.Status;
import com.delivery.tracking.service.IStatusService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tracking/status")
@RequiredArgsConstructor
@Tag(name = "Status", description = "Suivi des statuts de colis")
public class StatusController {

    private final IStatusService statusService;

    @PostMapping
    @Operation(summary = "Créer un nouveau statut")
    public ResponseEntity<TrackingResponseDTO> createStatus(@Valid @RequestBody TrackingCreateDTO trackingCreateDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(statusService.createStatus(trackingCreateDTO));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un statut par ID")
    public ResponseEntity<TrackingResponseDTO> getStatusById(@PathVariable Long id) {
        return ResponseEntity.ok(statusService.getStatusById(id));
    }

    @GetMapping
    @Operation(summary = "Récupérer tous les statuts")
    public ResponseEntity<List<TrackingResponseDTO>> getAllStatuses() {
        return ResponseEntity.ok(statusService.getAllStatuses());
    }

    @GetMapping("/package/{packageId}")
    @Operation(summary = "Récupérer l'historique de suivi d'un colis")
    public ResponseEntity<List<TrackingResponseDTO>> getPackageHistory(@PathVariable Long packageId) {
        return ResponseEntity.ok(statusService.getPackageHistory(packageId));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un statut")
    public ResponseEntity<Void> deleteStatus(@PathVariable Long id) {
        statusService.deleteStatus(id);
        return ResponseEntity.noContent().build();
    }
}
