package com.delivery.tracking.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "proofs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Proof {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "L'ID de la livraison est obligatoire")
    @Column(name = "delivery_id", nullable = false, unique = true)
    private Long deliveryId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ProofType type;

    @Column(length = 500)
    private String fileUrl;

    @Column(columnDefinition = "TEXT")
    private String signatureData;

    @Column(length = 10)
    private String deliveryCode;

    @Column(length = 200)
    private String recipientName;

    @Column(length = 500)
    private String notes;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime timestamp;

    public enum ProofType {
        SIGNATURE,
        PHOTO,
        CODE,
        SIGNATURE_AND_PHOTO
    }
}
