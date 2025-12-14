package com.delivery.tracking.repository;

import com.delivery.tracking.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {

    List<Event> findByPackageId(Long packageId);

    List<Event> findByPackageIdOrderByTimestampDesc(Long packageId);

    List<Event> findByEventType(String eventType);

    List<Event> findByCategory(Event.EventCategory category);

    List<Event> findByTimestampBetween(LocalDateTime start, LocalDateTime end);
}
