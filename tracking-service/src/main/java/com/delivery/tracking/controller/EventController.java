package com.delivery.tracking.controller;

import com.delivery.tracking.entity.Event;
import com.delivery.tracking.service.IEventService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tracking/events")
@RequiredArgsConstructor
@Tag(name = "Events", description = "Gestion des événements de suivi")
public class EventController {

    private final IEventService eventService;

    @PostMapping
    @Operation(summary = "Créer un nouvel événement")
    public ResponseEntity<Event> createEvent(@Valid @RequestBody Event event) {
        return ResponseEntity.status(HttpStatus.CREATED).body(eventService.createEvent(event));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un événement par ID")
    public ResponseEntity<Event> getEventById(@PathVariable Long id) {
        return ResponseEntity.ok(eventService.getEventById(id));
    }

    @GetMapping
    @Operation(summary = "Récupérer tous les événements")
    public ResponseEntity<List<Event>> getAllEvents() {
        return ResponseEntity.ok(eventService.getAllEvents());
    }

    @GetMapping("/package/{packageId}")
    @Operation(summary = "Récupérer les événements d'un colis")
    public ResponseEntity<List<Event>> getPackageEvents(@PathVariable Long packageId) {
        return ResponseEntity.ok(eventService.getPackageEvents(packageId));
    }

    @GetMapping("/type/{eventType}")
    @Operation(summary = "Récupérer les événements par type")
    public ResponseEntity<List<Event>> getEventsByType(@PathVariable String eventType) {
        return ResponseEntity.ok(eventService.getEventsByType(eventType));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un événement")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id) {
        eventService.deleteEvent(id);
        return ResponseEntity.noContent().build();
    }
}
