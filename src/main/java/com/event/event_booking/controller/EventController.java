package com.event.event_booking.controller;

import com.event.event_booking.dto.EventRequest;
import com.event.event_booking.entity.Event;
import com.event.event_booking.entity.Ticket;
import com.event.event_booking.service.EventService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;
import java.util.List;

@Controller
public class EventController {
    private final EventService eventService;

    public EventController(
            EventService eventService
    ) {
        this.eventService = eventService;
    }

    @QueryMapping()
    public List<Event> getAllEvents() {
        return eventService.getAllEvents();
    }

    @QueryMapping
    public Event getEventById(@Argument Integer id) {
        return eventService.getEventById(id);
    }

    @MutationMapping
    public Event createEvent(@Argument EventRequest request) {
        return eventService.createEvent(request);
    }

    @MutationMapping
    public Event updateEventLocation(@Argument String location, @Argument Integer id) {
        return eventService.updateEventLocation(location, id);
    }

    @MutationMapping
    public String deleteEventById(@Argument Integer id) {
        return eventService.deleteEventById(id);
    }

    @SchemaMapping(typeName = "Event", field = "tickets")
    public List<Ticket> tickets(Event event){
        return event.getTickets().stream().toList();
    }
}