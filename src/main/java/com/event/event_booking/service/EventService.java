package com.event.event_booking.service;

import com.event.event_booking.dto.EventRequest;
import com.event.event_booking.entity.Event;
import com.event.event_booking.exception.NotFoundException;
import com.event.event_booking.repository.EventRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.PessimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EventService {
    private static final Logger log = LoggerFactory.getLogger(EventService.class);
    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public Event createEvent(EventRequest request) {
        Event event = new Event(
                request.eventName(),
                request.eventLocation(),
                request.eventDate(),
                request.fromTime(),
                request.endTime(),
                request.numberOfTickets(),
                0
        );

        return eventRepository.save(event);
    }

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    public Event getEventById(Integer id) {
        return eventRepository.findById(id).orElseThrow(() ->
                new NotFoundException("Event with id " + id + " not found")
        );
    }

    @Transactional
    public Event updateEventLocation(String location, Integer id) {
        try {
            Event event = eventRepository.findByIdWithLock(id).orElseThrow(() ->
                    new NotFoundException("Event not found")
            );
            
            event.setEventLocation(location);
            log.info("------------->Location set for this transaction: {}", location);
            return eventRepository.save(event);
        } catch (PessimisticLockingFailureException e) {
            throw new RuntimeException("Event is currently being updated");
        }
    }

    public String deleteEventById(Integer id) {
        eventRepository.findById(id).orElseThrow(() ->
                new NotFoundException("Event not found")
        );

        eventRepository.deleteById(id);

        return "Successfully deleted";
    }

}
