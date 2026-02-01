package com.delivery.orders.service;

import com.delivery.orders.dto.DeliveryCreateDTO;
import com.delivery.orders.dto.OrderCreateDTO;
import com.delivery.orders.dto.OrderResponseDTO;
import com.delivery.orders.entity.Order;
import com.delivery.orders.mapper.OrderMapper;
import com.delivery.orders.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class OrderService implements IOrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final com.delivery.orders.repository.SenderRepository senderRepository;
    private final com.delivery.orders.repository.RecipientRepository recipientRepository;
    private final com.delivery.orders.repository.PackageRepository packageRepository;

    public OrderResponseDTO createOrder(OrderCreateDTO dto) {
        log.info("Creating new order: {}", dto.getOrderNumber());

        // 1. Create Sender
        com.delivery.orders.entity.Sender sender = new com.delivery.orders.entity.Sender();
        sender.setName(dto.getSenderName());
        sender.setAddress(dto.getSenderAddress());
        sender.setEmail(dto.getSenderEmail());
        sender.setPhone(dto.getSenderPhone());
        // Simple logic: always create new sender. In prod, check if exists based on
        // name/address
        sender = senderRepository.save(sender);

        // 2. Create Recipient
        com.delivery.orders.entity.Recipient recipient = new com.delivery.orders.entity.Recipient();
        recipient.setName(dto.getRecipientName());
        recipient.setAddress(dto.getRecipientAddress());
        recipient.setEmail(dto.getRecipientEmail());
        recipient.setPhone(dto.getRecipientPhone());
        recipient = recipientRepository.save(recipient);

        // 3. Create Order
        Order order = new Order();
        order.setOrderNumber(dto.getOrderNumber());
        order.setSender(sender);
        order.setRecipient(recipient);
        order.setStatus(Order.OrderStatus.PENDING);
        order.setCreatedAt(LocalDateTime.now());
        order.setUpdatedAt(LocalDateTime.now());

        // 4. Create Package
        com.delivery.orders.entity.Package pkg = new com.delivery.orders.entity.Package();
        pkg.setWeight(dto.getWeight());
        pkg.setDescription("Colis standard"); // Default description
        pkg.setOrder(order);
        pkg.setTrackingCode(java.util.UUID.randomUUID().toString());

        order.setPackages(List.of(pkg)); // One-to-Many

        Order savedOrder = orderRepository.save(order);

        return orderMapper.toDto(savedOrder);
    }

    @Transactional(readOnly = true)
    public OrderResponseDTO getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new org.springframework.web.server.ResponseStatusException(
                        org.springframework.http.HttpStatus.NOT_FOUND, "Commande non trouvée avec l'ID: " + id));
        return orderMapper.toDto(order);
    }

    @Transactional(readOnly = true)
    public OrderResponseDTO getOrderByNumber(String orderNumber) {
        Order order = orderRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() -> new org.springframework.web.server.ResponseStatusException(
                        org.springframework.http.HttpStatus.NOT_FOUND,
                        "Commande non trouvée avec le numéro: " + orderNumber));
        return orderMapper.toDto(order);
    }

    @Transactional(readOnly = true)
    public List<OrderResponseDTO> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(orderMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<OrderResponseDTO> getOrdersByStatus(Order.OrderStatus status) {
        return orderRepository.findByStatus(status).stream()
                .map(orderMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<OrderResponseDTO> getOrdersBySenderId(Long senderId) {
        return orderRepository.findBySenderId(senderId).stream()
                .map(orderMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<OrderResponseDTO> getOrdersByRecipientId(Long recipientId) {
        return orderRepository.findByRecipientId(recipientId).stream()
                .map(orderMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<OrderResponseDTO> getOrdersByDateRange(LocalDateTime start, LocalDateTime end) {
        return orderRepository.findByCreatedAtBetween(start, end).stream()
                .map(orderMapper::toDto)
                .toList();
    }

    public OrderResponseDTO updateOrder(Long id, Order orderDetails) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (orderDetails.getStatus() != null) {
            order.setStatus(orderDetails.getStatus());
        }
        if (orderDetails.getTotalAmount() != null) {
            order.setTotalAmount(orderDetails.getTotalAmount());
        }
        if (orderDetails.getNotes() != null) {
            order.setNotes(orderDetails.getNotes());
        }

        log.info("Updating order: {}", order.getOrderNumber());
        Order savedOrder = orderRepository.save(order);
        return orderMapper.toDto(savedOrder);
    }

    public void deleteOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        log.info("Deleting order: {}", order.getOrderNumber());
        orderRepository.delete(order);
    }

    private final OrderEventProducer orderEventProducer;
    // private final DeliveriesClient deliveriesClient; // Removed direct dependency

    public OrderResponseDTO confirmOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(Order.OrderStatus.CONFIRMED);
        log.info("Order confirmed: {}", order.getOrderNumber());
        Order savedOrder = orderRepository.save(order);

        // Trigger delivery creation via Kafka Event
        try {
            com.delivery.orders.event.OrderCreatedEvent event = com.delivery.orders.event.OrderCreatedEvent.builder()
                    .orderId(savedOrder.getId())
                    .orderNumber(savedOrder.getOrderNumber())
                    .recipientAddress(savedOrder.getRecipient().getAddress())
                    .weight(savedOrder.getPackages().isEmpty() ? 0.0
                            : savedOrder.getPackages().get(0).getWeight().doubleValue()) // Assuming 1 package for now
                    .status(savedOrder.getStatus().name())
                    .build();

            orderEventProducer.sendOrderCreatedEvent(event);
            log.info("OrderCreatedEvent queued for order: {}", savedOrder.getId());
        } catch (Exception e) {
            log.error("Failed to queue OrderCreatedEvent for order: {}", savedOrder.getId(), e);
        }

        return orderMapper.toDto(savedOrder);
    }

    public OrderResponseDTO cancelOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(Order.OrderStatus.CANCELLED);
        log.info("Order cancelled: {}", order.getOrderNumber());
        Order savedOrder = orderRepository.save(order);
        return orderMapper.toDto(savedOrder);
    }

    public OrderResponseDTO markAsDelivered(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(Order.OrderStatus.DELIVERED);
        log.info("Order marked as delivered: {}", order.getOrderNumber());
        Order savedOrder = orderRepository.save(order);
        return orderMapper.toDto(savedOrder);
    }

    public OrderResponseDTO markAsFailed(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(Order.OrderStatus.FAILED);
        log.info("Order marked as failed: {}", order.getOrderNumber());
        Order savedOrder = orderRepository.save(order);
        return orderMapper.toDto(savedOrder);
    }

    public com.delivery.orders.dto.OrderStatsDTO getStats() {
        long total = orderRepository.count();
        long delivered = orderRepository.countByStatus(Order.OrderStatus.DELIVERED);
        long failed = orderRepository.countByStatus(Order.OrderStatus.FAILED);
        // "En cours" = Pending + Processing + Shipped + Confirmed
        long pending = orderRepository.countByStatus(Order.OrderStatus.PENDING) +
                orderRepository.countByStatus(Order.OrderStatus.PROCESSING) +
                orderRepository.countByStatus(Order.OrderStatus.SHIPPED) +
                orderRepository.countByStatus(Order.OrderStatus.CONFIRMED);

        return new com.delivery.orders.dto.OrderStatsDTO(total, delivered, pending, failed);
    }
}
