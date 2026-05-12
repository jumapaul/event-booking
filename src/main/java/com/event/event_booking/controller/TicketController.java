package com.event.event_booking.controller;

import com.event.event_booking.dto.TicketRequest;
import com.event.event_booking.entity.Ticket;
import com.event.event_booking.service.TicketService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @MutationMapping
    public Ticket bookEvent(@Argument TicketRequest request) {
        return ticketService.bookEvent(request);
    }

    @QueryMapping
    public Ticket getTicketById(@Argument Integer id) {
        return ticketService.getTicketById(id);
    }

    @QueryMapping
    public List<Ticket> getAllEventTickets(@Argument Integer eventId) {
        return ticketService.getAllEventTickets(eventId);
    }
}
