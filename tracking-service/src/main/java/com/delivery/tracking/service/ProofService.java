package com.delivery.tracking.service;

import com.delivery.tracking.entity.Proof;
import com.delivery.tracking.repository.ProofRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class ProofService implements IProofService {

    private final ProofRepository proofRepository;

    public Proof createProof(Proof proof) {
        log.info("Creating new proof of type: {} for delivery: {}",
                proof.getType(), proof.getDeliveryId());
        return proofRepository.save(proof);
    }

    @Transactional(readOnly = true)
    public Proof getProofById(Long id) {
        return proofRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Preuve non trouvée avec l'ID: " + id));
    }

    @Transactional(readOnly = true)
    public Proof getProofByDeliveryId(Long deliveryId) {
        return proofRepository.findByDeliveryId(deliveryId)
                .orElseThrow(() -> new RuntimeException("Preuve non trouvée pour la livraison: " + deliveryId));
    }

    @Transactional(readOnly = true)
    public List<Proof> getAllProofs() {
        return proofRepository.findAll();
    }

    public Proof updateProof(Long id, Proof proofDetails) {
        Proof proof = getProofById(id);

        proof.setType(proofDetails.getType());
        proof.setFileUrl(proofDetails.getFileUrl());
        proof.setSignatureData(proofDetails.getSignatureData());
        proof.setDeliveryCode(proofDetails.getDeliveryCode());
        proof.setRecipientName(proofDetails.getRecipientName());
        proof.setNotes(proofDetails.getNotes());

        log.info("Updating proof: {}", id);
        return proofRepository.save(proof);
    }

    public void deleteProof(Long id) {
        Proof proof = getProofById(id);
        log.info("Deleting proof: {}", id);
        proofRepository.delete(proof);
    }
}
