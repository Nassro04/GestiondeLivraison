package com.delivery.orders.repository;

import com.delivery.orders.entity.Sender;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SenderRepository extends JpaRepository<Sender, Long> {

    Optional<Sender> findByEmail(String email);

    List<Sender> findByNameContainingIgnoreCase(String name);

    List<Sender> findByCompany(String company);
}
