package com.delivery.deliveries.service;

import com.delivery.deliveries.entity.Driver;

import java.util.List;

public interface IDriverService {
    Driver createDriver(Driver driver);

    Driver getDriverById(Long id);

    List<com.delivery.deliveries.dto.DriverResponseDTO> getAllDrivers();

    List<com.delivery.deliveries.dto.DriverResponseDTO> getAvailableDrivers();

    Driver updateDriver(Long id, Driver driverDetails);

    Driver updateDriverStatus(Long id, Driver.DriverStatus status);

    void deleteDriver(Long id);
}
