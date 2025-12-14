package com.delivery.deliveries.service;

import com.delivery.deliveries.entity.Vehicle;
import com.delivery.deliveries.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class VehicleService implements IVehicleService {

    private final VehicleRepository vehicleRepository;

    public Vehicle createVehicle(Vehicle vehicle) {
        log.info("Creating new vehicle: {}", vehicle.getLicensePlate());
        return vehicleRepository.save(vehicle);
    }

    @Transactional(readOnly = true)
    public Vehicle getVehicleById(Long id) {
        return vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Véhicule non trouvé avec l'ID: " + id));
    }

    @Transactional(readOnly = true)
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Vehicle> getAvailableVehicles() {
        return vehicleRepository.findByStatus(Vehicle.VehicleStatus.AVAILABLE);
    }

    public Vehicle updateVehicle(Long id, Vehicle vehicleDetails) {
        Vehicle vehicle = getVehicleById(id);

        vehicle.setLicensePlate(vehicleDetails.getLicensePlate());
        vehicle.setMake(vehicleDetails.getMake());
        vehicle.setModel(vehicleDetails.getModel());
        vehicle.setYear(vehicleDetails.getYear());
        vehicle.setType(vehicleDetails.getType());
        vehicle.setCapacityKg(vehicleDetails.getCapacityKg());
        vehicle.setVolumeM3(vehicleDetails.getVolumeM3());
        vehicle.setMileage(vehicleDetails.getMileage());

        log.info("Updating vehicle: {}", vehicle.getLicensePlate());
        return vehicleRepository.save(vehicle);
    }

    public Vehicle updateVehicleStatus(Long id, Vehicle.VehicleStatus status) {
        Vehicle vehicle = getVehicleById(id);
        vehicle.setStatus(status);
        log.info("Vehicle {} status updated to {}", id, status);
        return vehicleRepository.save(vehicle);
    }

    public void deleteVehicle(Long id) {
        Vehicle vehicle = getVehicleById(id);
        log.info("Deleting vehicle: {}", vehicle.getLicensePlate());
        vehicleRepository.delete(vehicle);
    }
}
