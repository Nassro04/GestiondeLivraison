package com.delivery.tracking.repository;

import com.delivery.tracking.entity.Proof;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProofRepository extends JpaRepository<Proof, Long> {

    Optional<Proof> findByDeliveryId(Long deliveryId);

    List<Proof> findByType(Proof.ProofType type);
}
