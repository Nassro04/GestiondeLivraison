package com.delivery.orders.controller;

import com.delivery.orders.entity.Sender;
import com.delivery.orders.service.ISenderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/senders")
@RequiredArgsConstructor
@Tag(name = "Senders", description = "Gestion des expéditeurs")
public class SenderController {

    private final ISenderService senderService;

    @PostMapping
    @Operation(summary = "Créer un nouvel expéditeur")
    public ResponseEntity<Sender> createSender(@Valid @RequestBody Sender sender) {
        Sender createdSender = senderService.createSender(sender);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdSender);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un expéditeur par ID")
    public ResponseEntity<Sender> getSenderById(@PathVariable Long id) {
        Sender sender = senderService.getSenderById(id);
        return ResponseEntity.ok(sender);
    }

    @GetMapping
    @Operation(summary = "Récupérer tous les expéditeurs")
    public ResponseEntity<List<Sender>> getAllSenders() {
        List<Sender> senders = senderService.getAllSenders();
        return ResponseEntity.ok(senders);
    }

    @GetMapping("/search")
    @Operation(summary = "Rechercher des expéditeurs par nom")
    public ResponseEntity<List<Sender>> searchSenders(@RequestParam String name) {
        List<Sender> senders = senderService.searchSendersByName(name);
        return ResponseEntity.ok(senders);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un expéditeur")
    public ResponseEntity<Sender> updateSender(@PathVariable Long id, @Valid @RequestBody Sender sender) {
        Sender updatedSender = senderService.updateSender(id, sender);
        return ResponseEntity.ok(updatedSender);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un expéditeur")
    public ResponseEntity<Void> deleteSender(@PathVariable Long id) {
        senderService.deleteSender(id);
        return ResponseEntity.noContent().build();
    }
}
