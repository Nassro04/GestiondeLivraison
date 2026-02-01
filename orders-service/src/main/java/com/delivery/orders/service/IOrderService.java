package com.delivery.orders.service;

import com.delivery.orders.dto.OrderCreateDTO;
import com.delivery.orders.dto.OrderResponseDTO;
import com.delivery.orders.entity.Order;
import java.time.LocalDateTime;
import java.util.List;

public interface IOrderService {
    OrderResponseDTO createOrder(OrderCreateDTO orderCreateDTO);

    OrderResponseDTO getOrderById(Long id);

    OrderResponseDTO getOrderByNumber(String orderNumber);

    List<OrderResponseDTO> getAllOrders();

    List<OrderResponseDTO> getOrdersByStatus(Order.OrderStatus status);

    List<OrderResponseDTO> getOrdersBySenderId(Long senderId);

    List<OrderResponseDTO> getOrdersByRecipientId(Long recipientId);

    List<OrderResponseDTO> getOrdersByDateRange(LocalDateTime start, LocalDateTime end);

    OrderResponseDTO updateOrder(Long id, Order orderDetails);

    void deleteOrder(Long id);

    OrderResponseDTO confirmOrder(Long id);

    OrderResponseDTO cancelOrder(Long id);

    OrderResponseDTO markAsDelivered(Long id);

    OrderResponseDTO markAsFailed(Long id);

    com.delivery.orders.dto.OrderStatsDTO getStats();
}
