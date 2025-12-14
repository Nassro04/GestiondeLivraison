package com.delivery.tracking.repository;

import com.delivery.tracking.entity.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LocationRepository extends JpaRepository<Location, Long> {

    List<Location> findByCity(String city);

    List<Location> findByCountry(String country);
}
