package com.delivery.orders.controller;

import com.delivery.orders.entity.Recipient;
import com.delivery.orders.service.IRecipientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recipients")
@RequiredArgsConstructor
@Tag(name = "Recipients", description = "Gestion des destinataires")
public class RecipientController {

    private final IRecipientService recipientService;

    @PostMapping
    @Operation(summary = "Créer un nouveau destinataire")
    public ResponseEntity<Recipient> createRecipient(@Valid @RequestBody Recipient recipient) {
        Recipient createdRecipient = recipientService.createRecipient(recipient);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdRecipient);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un destinataire par ID")
    public ResponseEntity<Recipient> getRecipientById(@PathVariable Long id) {
        Recipient recipient = recipientService.getRecipientById(id);
        return ResponseEntity.ok(recipient);
    }

    @GetMapping
    @Operation(summary = "Récupérer tous les destinataires")
    public ResponseEntity<List<Recipient>> getAllRecipients() {
        List<Recipient> recipients = recipientService.getAllRecipients();
        return ResponseEntity.ok(recipients);
    }

    @GetMapping("/search")
    @Operation(summary = "Rechercher des destinataires par nom")
    public ResponseEntity<List<Recipient>> searchRecipients(@RequestParam String name) {
        List<Recipient> recipients = recipientService.searchRecipientsByName(name);
        return ResponseEntity.ok(recipients);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un destinataire")
    public ResponseEntity<Recipient> updateRecipient(@PathVariable Long id, @Valid @RequestBody Recipient recipient) {
        Recipient updatedRecipient = recipientService.updateRecipient(id, recipient);
        return ResponseEntity.ok(updatedRecipient);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un destinataire")
    public ResponseEntity<Void> deleteRecipient(@PathVariable Long id) {
        recipientService.deleteRecipient(id);
        return ResponseEntity.noContent().build();
    }
}
