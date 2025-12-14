package com.delivery.deliveries.service;

import com.delivery.deliveries.entity.Vehicle;

import java.util.List;

public interface IVehicleService {
    Vehicle createVehicle(Vehicle vehicle);
    Vehicle getVehicleById(Long id);
    List<Vehicle> getAllVehicles();
    List<Vehicle> getAvailableVehicles();
    Vehicle updateVehicle(Long id, Vehicle vehicleDetails);
    Vehicle updateVehicleStatus(Long id, Vehicle.VehicleStatus status);
    void deleteVehicle(Long id);
}
