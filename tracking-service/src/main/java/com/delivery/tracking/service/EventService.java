package com.delivery.tracking.service;

import com.delivery.tracking.entity.Event;
import com.delivery.tracking.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
@Transactional
public class EventService implements IEventService {

    private static final Logger log = LoggerFactory.getLogger(EventService.class);

    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public Event createEvent(Event event) {
        log.info("Creating new event: {} for package: {}",
                event.getEventType(), event.getPackageId());
        return eventRepository.save(event);
    }

    @Transactional(readOnly = true)
    public Event getEventById(Long id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Événement non trouvé avec l'ID: " + id));
    }

    @Transactional(readOnly = true)
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Event> getPackageEvents(Long packageId) {
        return eventRepository.findByPackageIdOrderByTimestampDesc(packageId);
    }

    @Transactional(readOnly = true)
    public List<Event> getEventsByType(String eventType) {
        return eventRepository.findByEventType(eventType);
    }

    public void deleteEvent(Long id) {
        Event event = getEventById(id);
        log.info("Deleting event: {}", id);
        eventRepository.delete(event);
    }
}
