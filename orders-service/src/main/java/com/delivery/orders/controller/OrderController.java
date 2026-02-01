package com.delivery.orders.controller;

import com.delivery.orders.dto.OrderCreateDTO;
import com.delivery.orders.dto.OrderResponseDTO;
import com.delivery.orders.entity.Order;
import com.delivery.orders.service.IOrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@Tag(name = "Orders", description = "Gestion des commandes")
public class OrderController {

    private final IOrderService orderService;

    @PostMapping
    @Operation(summary = "Créer une nouvelle commande")
    public ResponseEntity<OrderResponseDTO> createOrder(@Valid @RequestBody OrderCreateDTO orderCreateDTO) {
        OrderResponseDTO createdOrder = orderService.createOrder(orderCreateDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdOrder);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer une commande par ID")
    public ResponseEntity<OrderResponseDTO> getOrderById(@PathVariable Long id) {
        OrderResponseDTO order = orderService.getOrderById(id);
        return ResponseEntity.ok(order);
    }

    @GetMapping("/number/{orderNumber}")
    @Operation(summary = "Récupérer une commande par numéro")
    public ResponseEntity<OrderResponseDTO> getOrderByNumber(@PathVariable String orderNumber) {
        OrderResponseDTO order = orderService.getOrderByNumber(orderNumber);
        return ResponseEntity.ok(order);
    }

    @GetMapping
    @Operation(summary = "Récupérer toutes les commandes")
    public ResponseEntity<List<OrderResponseDTO>> getAllOrders() {
        List<OrderResponseDTO> orders = orderService.getAllOrders();
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Récupérer les commandes par statut")
    public ResponseEntity<List<OrderResponseDTO>> getOrdersByStatus(@PathVariable Order.OrderStatus status) {
        List<OrderResponseDTO> orders = orderService.getOrdersByStatus(status);
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/sender/{senderId}")
    @Operation(summary = "Récupérer les commandes d'un expéditeur")
    public ResponseEntity<List<OrderResponseDTO>> getOrdersBySender(@PathVariable Long senderId) {
        List<OrderResponseDTO> orders = orderService.getOrdersBySenderId(senderId);
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/recipient/{recipientId}")
    @Operation(summary = "Récupérer les commandes d'un destinataire")
    public ResponseEntity<List<OrderResponseDTO>> getOrdersByRecipient(@PathVariable Long recipientId) {
        List<OrderResponseDTO> orders = orderService.getOrdersByRecipientId(recipientId);
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/dateRange")
    @Operation(summary = "Récupérer les commandes par plage de dates")
    public ResponseEntity<List<OrderResponseDTO>> getOrdersByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        List<OrderResponseDTO> orders = orderService.getOrdersByDateRange(start, end);
        return ResponseEntity.ok(orders);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour une commande")
    public ResponseEntity<OrderResponseDTO> updateOrder(@PathVariable Long id, @RequestBody Order order) {
        OrderResponseDTO updatedOrder = orderService.updateOrder(id, order);
        return ResponseEntity.ok(updatedOrder);
    }

    @PutMapping("/{id}/confirm")
    @Operation(summary = "Confirmer une commande")
    public ResponseEntity<OrderResponseDTO> confirmOrder(@PathVariable Long id) {
        OrderResponseDTO confirmedOrder = orderService.confirmOrder(id);
        return ResponseEntity.ok(confirmedOrder);
    }

    @PutMapping("/{id}/cancel")
    @Operation(summary = "Annuler une commande")
    public ResponseEntity<OrderResponseDTO> cancelOrder(@PathVariable Long id) {
        OrderResponseDTO cancelledOrder = orderService.cancelOrder(id);
        return ResponseEntity.ok(cancelledOrder);
    }

    @PutMapping("/{id}/delivered")
    @Operation(summary = "Marquer une commande comme livrée")
    public ResponseEntity<OrderResponseDTO> markAsDelivered(@PathVariable Long id) {
        OrderResponseDTO deliveredOrder = orderService.markAsDelivered(id);
        return ResponseEntity.ok(deliveredOrder);
    }

    @PutMapping("/{id}/failed")
    @Operation(summary = "Marquer une commande comme échouée")
    public ResponseEntity<OrderResponseDTO> markAsFailed(@PathVariable Long id) {
        OrderResponseDTO failedOrder = orderService.markAsFailed(id);
        return ResponseEntity.ok(failedOrder);
    }

    @GetMapping("/stats")
    @Operation(summary = "Récupérer les statistiques des commandes")
    public ResponseEntity<com.delivery.orders.dto.OrderStatsDTO> getStats() {
        return ResponseEntity.ok(orderService.getStats());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une commande")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {
        orderService.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }
}
