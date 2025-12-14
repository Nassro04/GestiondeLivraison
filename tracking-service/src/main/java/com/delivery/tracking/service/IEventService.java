package com.delivery.tracking.service;

import com.delivery.tracking.entity.Event;

import java.util.List;

public interface IEventService {
    Event createEvent(Event event);
    Event getEventById(Long id);
    List<Event> getAllEvents();
    List<Event> getPackageEvents(Long packageId);
    List<Event> getEventsByType(String eventType);
    void deleteEvent(Long id);
}
