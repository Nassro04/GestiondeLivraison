package com.delivery.tracking.service;

import com.delivery.tracking.entity.Proof;

import java.util.List;

public interface IProofService {
    Proof createProof(Proof proof);
    Proof getProofById(Long id);
    Proof getProofByDeliveryId(Long deliveryId);
    List<Proof> getAllProofs();
    Proof updateProof(Long id, Proof proofDetails);
    void deleteProof(Long id);
}
