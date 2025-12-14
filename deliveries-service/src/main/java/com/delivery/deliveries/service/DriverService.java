package com.delivery.deliveries.service;

import com.delivery.deliveries.entity.Driver;
import com.delivery.deliveries.repository.DriverRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class DriverService implements IDriverService {

    private static final Logger log = LoggerFactory.getLogger(DriverService.class);

    private final DriverRepository driverRepository;
    private final com.delivery.deliveries.mapper.DeliveryMapper deliveryMapper;

    public DriverService(DriverRepository driverRepository,
            com.delivery.deliveries.mapper.DeliveryMapper deliveryMapper) {
        this.driverRepository = driverRepository;
        this.deliveryMapper = deliveryMapper;
    }

    public Driver createDriver(Driver driver) {
        log.info("Creating new driver: {} {}", driver.getFirstName(), driver.getLastName());
        return driverRepository.save(driver);
    }

    @Transactional(readOnly = true)
    public Driver getDriverById(Long id) {
        return driverRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Chauffeur non trouvé avec l'ID: " + id));
    }

    @Transactional(readOnly = true)
    public List<com.delivery.deliveries.dto.DriverResponseDTO> getAllDrivers() {
        return driverRepository.findAll().stream()
                .map(deliveryMapper::toDriverDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<com.delivery.deliveries.dto.DriverResponseDTO> getAvailableDrivers() {
        return driverRepository.findByStatus(Driver.DriverStatus.AVAILABLE).stream()
                .map(deliveryMapper::toDriverDto)
                .toList();
    }

    public Driver updateDriver(Long id, Driver driverDetails) {
        Driver driver = getDriverById(id);

        driver.setFirstName(driverDetails.getFirstName());
        driver.setLastName(driverDetails.getLastName());
        driver.setEmail(driverDetails.getEmail());
        driver.setPhone(driverDetails.getPhone());
        driver.setLicenseNumber(driverDetails.getLicenseNumber());
        driver.setYearsOfExperience(driverDetails.getYearsOfExperience());

        log.info("Updating driver: {} {}", driver.getFirstName(), driver.getLastName());
        return driverRepository.save(driver);
    }

    public Driver updateDriverStatus(Long id, Driver.DriverStatus status) {
        Driver driver = getDriverById(id);
        driver.setStatus(status);
        log.info("Driver {} status updated to {}", id, status);
        return driverRepository.save(driver);
    }

    public void deleteDriver(Long id) {
        Driver driver = getDriverById(id);
        log.info("Deleting driver: {} {}", driver.getFirstName(), driver.getLastName());
        driverRepository.delete(driver);
    }
}
