package com.delivery.deliveries.repository;

import com.delivery.deliveries.entity.Route;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface RouteRepository extends JpaRepository<Route, Long> {

    List<Route> findByDate(LocalDate date);

    List<Route> findByStatus(Route.RouteStatus status);

    List<Route> findByDateBetween(LocalDate start, LocalDate end);
}
