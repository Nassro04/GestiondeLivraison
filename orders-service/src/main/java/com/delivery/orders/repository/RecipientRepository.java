package com.delivery.orders.repository;

import com.delivery.orders.entity.Recipient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RecipientRepository extends JpaRepository<Recipient, Long> {

    Optional<Recipient> findByEmail(String email);

    List<Recipient> findByNameContainingIgnoreCase(String name);

    List<Recipient> findByCity(String city);
}
