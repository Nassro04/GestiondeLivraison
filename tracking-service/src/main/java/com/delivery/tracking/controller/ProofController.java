package com.delivery.tracking.controller;

import com.delivery.tracking.entity.Proof;
import com.delivery.tracking.service.IProofService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tracking/proofs")
@RequiredArgsConstructor
@Tag(name = "Proofs", description = "Gestion des preuves de livraison")
public class ProofController {

    private final IProofService proofService;

    @PostMapping
    @Operation(summary = "Créer une nouvelle preuve de livraison")
    public ResponseEntity<Proof> createProof(@Valid @RequestBody Proof proof) {
        return ResponseEntity.status(HttpStatus.CREATED).body(proofService.createProof(proof));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer une preuve par ID")
    public ResponseEntity<Proof> getProofById(@PathVariable Long id) {
        return ResponseEntity.ok(proofService.getProofById(id));
    }

    @GetMapping("/delivery/{deliveryId}")
    @Operation(summary = "Récupérer la preuve d'une livraison")
    public ResponseEntity<Proof> getProofByDeliveryId(@PathVariable Long deliveryId) {
        return ResponseEntity.ok(proofService.getProofByDeliveryId(deliveryId));
    }

    @GetMapping
    @Operation(summary = "Récupérer toutes les preuves")
    public ResponseEntity<List<Proof>> getAllProofs() {
        return ResponseEntity.ok(proofService.getAllProofs());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour une preuve")
    public ResponseEntity<Proof> updateProof(@PathVariable Long id, @Valid @RequestBody Proof proof) {
        return ResponseEntity.ok(proofService.updateProof(id, proof));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une preuve")
    public ResponseEntity<Void> deleteProof(@PathVariable Long id) {
        proofService.deleteProof(id);
        return ResponseEntity.noContent().build();
    }
}
