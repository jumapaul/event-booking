package com.event.event_booking.dto;

public record TicketRequest(
        String name,
        Integer eventId
) {
}
