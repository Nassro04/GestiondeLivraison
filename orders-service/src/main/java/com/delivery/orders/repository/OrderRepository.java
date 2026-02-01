package com.delivery.orders.repository;

import com.delivery.orders.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    Optional<Order> findByOrderNumber(String orderNumber);

    List<Order> findByStatus(Order.OrderStatus status);

    List<Order> findBySenderId(Long senderId);

    List<Order> findByRecipientId(Long recipientId);

    List<Order> findByCreatedAtBetween(LocalDateTime start, LocalDateTime end);

    @Query("SELECT o FROM Order o WHERE o.sender.id = :senderId AND o.status = :status")
    List<Order> findBySenderIdAndStatus(Long senderId, Order.OrderStatus status);

    long countByStatus(Order.OrderStatus status);
}
