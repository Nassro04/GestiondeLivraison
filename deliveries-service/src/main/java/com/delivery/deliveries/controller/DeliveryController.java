package com.delivery.deliveries.controller;

import com.delivery.deliveries.dto.DeliveryCreateDTO;
import com.delivery.deliveries.dto.DeliveryResponseDTO;
import com.delivery.deliveries.entity.Delivery;
import com.delivery.deliveries.service.IDeliveryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/deliveries")
@RequiredArgsConstructor
@Tag(name = "Deliveries", description = "Gestion des livraisons")
public class DeliveryController {

    private final IDeliveryService deliveryService;

    @PostMapping
    @Operation(summary = "Créer une nouvelle livraison")
    public ResponseEntity<DeliveryResponseDTO> createDelivery(@Valid @RequestBody DeliveryCreateDTO deliveryCreateDTO) {
        DeliveryResponseDTO created = deliveryService.createDelivery(deliveryCreateDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer une livraison par ID")
    public ResponseEntity<DeliveryResponseDTO> getDeliveryById(@PathVariable Long id) {
        return ResponseEntity.ok(deliveryService.getDeliveryById(id));
    }

    @GetMapping
    @Operation(summary = "Récupérer toutes les livraisons")
    public ResponseEntity<List<DeliveryResponseDTO>> getAllDeliveries() {
        return ResponseEntity.ok(deliveryService.getAllDeliveries());
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Récupérer les livraisons par statut")
    public ResponseEntity<List<DeliveryResponseDTO>> getDeliveriesByStatus(
            @PathVariable Delivery.DeliveryStatus status) {
        return ResponseEntity.ok(deliveryService.getDeliveriesByStatus(status));
    }

    @GetMapping("/driver/{driverId}")
    @Operation(summary = "Récupérer les livraisons d'un chauffeur")
    public ResponseEntity<List<DeliveryResponseDTO>> getDeliveriesByDriver(@PathVariable Long driverId) {
        return ResponseEntity.ok(deliveryService.getDeliveriesByDriver(driverId));
    }

    @GetMapping("/route/{routeId}")
    @Operation(summary = "Récupérer les livraisons d'une route")
    public ResponseEntity<List<DeliveryResponseDTO>> getDeliveriesByRoute(@PathVariable Long routeId) {
        return ResponseEntity.ok(deliveryService.getDeliveriesByRoute(routeId));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour une livraison")
    public ResponseEntity<DeliveryResponseDTO> updateDelivery(@PathVariable Long id, @RequestBody Delivery delivery) {
        return ResponseEntity.ok(deliveryService.updateDelivery(id, delivery));
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "Mettre à jour le statut d'une livraison")
    public ResponseEntity<DeliveryResponseDTO> updateDeliveryStatus(@PathVariable Long id,
            @RequestParam Delivery.DeliveryStatus status) {
        return ResponseEntity.ok(deliveryService.updateDeliveryStatus(id, status));
    }

    @PutMapping("/{id}/delivered")
    @Operation(summary = "Marquer comme livrée")
    public ResponseEntity<DeliveryResponseDTO> markAsDelivered(@PathVariable Long id) {
        return ResponseEntity.ok(deliveryService.markAsDelivered(id));
    }

    @GetMapping("/stats")
    @Operation(summary = "Récupérer les statistiques")
    public ResponseEntity<com.delivery.deliveries.dto.DeliveryStatsDTO> getStats() {
        return ResponseEntity.ok(deliveryService.getStats());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une livraison")
    public ResponseEntity<Void> deleteDelivery(@PathVariable Long id) {
        deliveryService.deleteDelivery(id);
        return ResponseEntity.noContent().build();
    }
}
