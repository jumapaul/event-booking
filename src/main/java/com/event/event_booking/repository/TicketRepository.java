package com.event.event_booking.repository;

import com.event.event_booking.entity.Event;
import com.event.event_booking.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Integer> {

    List<Ticket> findAllByEvent(Event event);
}
