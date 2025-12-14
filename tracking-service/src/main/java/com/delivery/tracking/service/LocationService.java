package com.delivery.tracking.service;

import com.delivery.tracking.entity.Location;
import com.delivery.tracking.repository.LocationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class LocationService implements ILocationService {

    private final LocationRepository locationRepository;

    public Location createLocation(Location location) {
        log.info("Creating new location: {}, {}", location.getLatitude(), location.getLongitude());
        return locationRepository.save(location);
    }

    @Transactional(readOnly = true)
    public Location getLocationById(Long id) {
        return locationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Localisation non trouvée avec l'ID: " + id));
    }

    @Transactional(readOnly = true)
    public List<Location> getAllLocations() {
        return locationRepository.findAll();
    }

    public Location updateLocation(Long id, Location locationDetails) {
        Location location = getLocationById(id);

        location.setLatitude(locationDetails.getLatitude());
        location.setLongitude(locationDetails.getLongitude());
        location.setFormattedAddress(locationDetails.getFormattedAddress());
        location.setCity(locationDetails.getCity());
        location.setPostalCode(locationDetails.getPostalCode());
        location.setCountry(locationDetails.getCountry());

        log.info("Updating location: {}", id);
        return locationRepository.save(location);
    }

    public void deleteLocation(Long id) {
        Location location = getLocationById(id);
        log.info("Deleting location: {}", id);
        locationRepository.delete(location);
    }
}
