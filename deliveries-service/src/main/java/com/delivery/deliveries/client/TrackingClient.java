package com.delivery.deliveries.client;

import com.delivery.deliveries.dto.TrackingCreateDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "TRACKING-SERVICE")
public interface TrackingClient {

    @PostMapping("/api/tracking/status")
    void createStatus(@RequestBody TrackingCreateDTO trackingCreateDTO);
}
