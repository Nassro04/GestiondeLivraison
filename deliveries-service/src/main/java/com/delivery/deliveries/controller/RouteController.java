package com.delivery.deliveries.controller;

import com.delivery.deliveries.entity.Route;
import com.delivery.deliveries.service.IRouteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/routes")
@RequiredArgsConstructor
@Tag(name = "Routes", description = "Gestion des itinéraires")
public class RouteController {

    private final IRouteService routeService;

    @PostMapping
    @Operation(summary = "Créer un nouvel itinéraire")
    public ResponseEntity<Route> createRoute(@Valid @RequestBody Route route) {
        return ResponseEntity.status(HttpStatus.CREATED).body(routeService.createRoute(route));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un itinéraire par ID")
    public ResponseEntity<Route> getRouteById(@PathVariable Long id) {
        return ResponseEntity.ok(routeService.getRouteById(id));
    }

    @GetMapping
    @Operation(summary = "Récupérer tous les itinéraires")
    public ResponseEntity<List<Route>> getAllRoutes() {
        return ResponseEntity.ok(routeService.getAllRoutes());
    }

    @GetMapping("/date/{date}")
    @Operation(summary = "Récupérer les itinéraires par date")
    public ResponseEntity<List<Route>> getRoutesByDate(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(routeService.getRoutesByDate(date));
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Récupérer les itinéraires par statut")
    public ResponseEntity<List<Route>> getRoutesByStatus(@PathVariable Route.RouteStatus status) {
        return ResponseEntity.ok(routeService.getRoutesByStatus(status));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un itinéraire")
    public ResponseEntity<Route> updateRoute(@PathVariable Long id, @Valid @RequestBody Route route) {
        return ResponseEntity.ok(routeService.updateRoute(id, route));
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "Mettre à jour le statut d'un itinéraire")
    public ResponseEntity<Route> updateRouteStatus(@PathVariable Long id, @RequestParam Route.RouteStatus status) {
        return ResponseEntity.ok(routeService.updateRouteStatus(id, status));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un itinéraire")
    public ResponseEntity<Void> deleteRoute(@PathVariable Long id) {
        routeService.deleteRoute(id);
        return ResponseEntity.noContent().build();
    }
}
