package com.event.event_booking.service;

import com.event.event_booking.dto.TicketRequest;
import com.event.event_booking.entity.Event;
import com.event.event_booking.entity.Ticket;
import com.event.event_booking.exception.NotFoundException;
import com.event.event_booking.repository.EventRepository;
import com.event.event_booking.repository.TicketRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TicketService {
    private final TicketRepository ticketRepository;
    private final EventRepository eventRepository;

    public TicketService(TicketRepository ticketRepository, EventRepository eventRepository) {
        this.ticketRepository = ticketRepository;
        this.eventRepository = eventRepository;
    }

    @Transactional
    public Ticket bookEvent(TicketRequest request) {
        Event event = eventRepository.findById(request.eventId()).orElseThrow(() ->
                new NotFoundException("Event with id " + request.eventId() + " not found")
        );

        Ticket ticket = new Ticket(
                request.name(),
                event.getBookedTickets() + 1,
                event
        );

        Ticket ticket1 = ticketRepository.save(ticket);

        event.setBookedTickets(event.getBookedTickets() + 1);
        event.setNumberOfTickets(event.getNumberOfTickets() - 1);
        eventRepository.save(event);
        return ticket1;
    }

    public Ticket getTicketById(Integer id) {
        return ticketRepository.findById(id).orElseThrow(() ->
                new NotFoundException("Ticket not found")
        );
    }

    public List<Ticket> getAllEventTickets(Integer eventId) {
        Event event = eventRepository.findById(eventId).orElseThrow(() ->
                new NotFoundException("Event not found")
        );

        return ticketRepository.findAllByEvent(event);
    }
}
