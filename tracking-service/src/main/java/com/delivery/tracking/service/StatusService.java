package com.delivery.tracking.service;

import com.delivery.tracking.dto.TrackingCreateDTO;
import com.delivery.tracking.dto.TrackingResponseDTO;
import com.delivery.tracking.entity.Status;
import com.delivery.tracking.mapper.TrackingMapper;
import com.delivery.tracking.repository.StatusRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
@Transactional
public class StatusService implements IStatusService {

    private static final Logger log = LoggerFactory.getLogger(StatusService.class);

    private final StatusRepository statusRepository;

    private final TrackingMapper trackingMapper;

    public StatusService(StatusRepository statusRepository, TrackingMapper trackingMapper) {
        this.statusRepository = statusRepository;
        this.trackingMapper = trackingMapper;
    }

    public TrackingResponseDTO createStatus(TrackingCreateDTO trackingCreateDTO) {
        log.info("Creating new status: {} for order: {}",
                trackingCreateDTO.getStatus(), trackingCreateDTO.getOrderId());
        Status status = trackingMapper.toEntity(trackingCreateDTO);
        status.setTimestamp(java.time.LocalDateTime.now());
        Status saved = statusRepository.save(status);
        return trackingMapper.toDto(saved);
    }

    @Transactional(readOnly = true)
    public TrackingResponseDTO getStatusById(Long id) {
        Status status = statusRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Statut non trouvé avec l'ID: " + id));
        return trackingMapper.toDto(status);
    }

    @Transactional(readOnly = true)
    public List<TrackingResponseDTO> getAllStatuses() {
        return statusRepository.findAll().stream()
                .map(trackingMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<TrackingResponseDTO> getPackageHistory(Long packageId) {
        return statusRepository.findByPackageIdOrderByTimestampDesc(packageId).stream()
                .map(trackingMapper::toDto)
                .toList();
    }

    public void deleteStatus(Long id) {
        Status status = statusRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Statut non trouvé avec l'ID: " + id));
        log.info("Deleting status: {}", id);
        statusRepository.delete(status);
    }
}
