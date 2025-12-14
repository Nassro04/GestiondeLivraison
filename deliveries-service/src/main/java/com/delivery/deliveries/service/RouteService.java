package com.delivery.deliveries.service;

import com.delivery.deliveries.entity.Route;
import com.delivery.deliveries.repository.RouteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class RouteService implements IRouteService {

    private final RouteRepository routeRepository;

    public Route createRoute(Route route) {
        log.info("Creating new route: {}", route.getName());
        return routeRepository.save(route);
    }

    @Transactional(readOnly = true)
    public Route getRouteById(Long id) {
        return routeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Itinéraire non trouvé avec l'ID: " + id));
    }

    @Transactional(readOnly = true)
    public List<Route> getAllRoutes() {
        return routeRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Route> getRoutesByDate(LocalDate date) {
        return routeRepository.findByDate(date);
    }

    @Transactional(readOnly = true)
    public List<Route> getRoutesByStatus(Route.RouteStatus status) {
        return routeRepository.findByStatus(status);
    }

    public Route updateRoute(Long id, Route routeDetails) {
        Route route = getRouteById(id);

        route.setName(routeDetails.getName());
        route.setDate(routeDetails.getDate());
        route.setTotalDistanceKm(routeDetails.getTotalDistanceKm());
        route.setEstimatedDurationMinutes(routeDetails.getEstimatedDurationMinutes());
        route.setNotes(routeDetails.getNotes());

        log.info("Updating route: {}", route.getName());
        return routeRepository.save(route);
    }

    public Route updateRouteStatus(Long id, Route.RouteStatus status) {
        Route route = getRouteById(id);
        route.setStatus(status);
        log.info("Route {} status updated to {}", id, status);
        return routeRepository.save(route);
    }

    public void deleteRoute(Long id) {
        Route route = getRouteById(id);
        log.info("Deleting route: {}", route.getName());
        routeRepository.delete(route);
    }
}
