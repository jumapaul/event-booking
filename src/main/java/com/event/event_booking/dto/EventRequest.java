package com.event.event_booking.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public record EventRequest(
        String eventName,
        String eventLocation,
        LocalDate eventDate,
        LocalTime fromTime,
        LocalTime endTime,
        Integer numberOfTickets
) {
}
