package com.delivery.tracking.service;

import com.delivery.tracking.dto.TrackingCreateDTO;
import com.delivery.tracking.dto.TrackingResponseDTO;
import com.delivery.tracking.entity.Status;
import java.util.List;

public interface IStatusService {
    TrackingResponseDTO createStatus(TrackingCreateDTO trackingCreateDTO);

    TrackingResponseDTO getStatusById(Long id);

    List<TrackingResponseDTO> getAllStatuses();

    List<TrackingResponseDTO> getPackageHistory(Long packageId);

    void deleteStatus(Long id);
}
