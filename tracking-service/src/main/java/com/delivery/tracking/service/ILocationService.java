package com.delivery.tracking.service;

import com.delivery.tracking.entity.Location;

import java.util.List;

public interface ILocationService {
    Location createLocation(Location location);
    Location getLocationById(Long id);
    List<Location> getAllLocations();
    Location updateLocation(Long id, Location locationDetails);
    void deleteLocation(Long id);
}
