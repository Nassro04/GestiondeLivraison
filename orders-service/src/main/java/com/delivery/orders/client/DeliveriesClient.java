package com.delivery.orders.client;

import com.delivery.orders.dto.DeliveryCreateDTO;
import com.delivery.orders.dto.DeliveryResponseDTO;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "DELIVERIES-SERVICE")
public interface DeliveriesClient {

    @PostMapping("/api/deliveries")
    @CircuitBreaker(name = "deliveriesService", fallbackMethod = "createDeliveryFallback")
    DeliveryResponseDTO createDelivery(@RequestBody DeliveryCreateDTO deliveryCreateDTO);

    default DeliveryResponseDTO createDeliveryFallback(DeliveryCreateDTO deliveryCreateDTO, Throwable t) {
        // Fallback logic: return a default response or log the error
        // For now, returning null or a specific error object
        return null;
    }
}
