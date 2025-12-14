package com.delivery.deliveries.service;

import com.delivery.deliveries.entity.Route;

import java.time.LocalDate;
import java.util.List;

public interface IRouteService {
    Route createRoute(Route route);
    Route getRouteById(Long id);
    List<Route> getAllRoutes();
    List<Route> getRoutesByDate(LocalDate date);
    List<Route> getRoutesByStatus(Route.RouteStatus status);
    Route updateRoute(Long id, Route routeDetails);
    Route updateRouteStatus(Long id, Route.RouteStatus status);
    void deleteRoute(Long id);
}
