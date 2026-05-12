package com.event.event_booking.entity;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Set;

@Entity
@EntityListeners(AuditingEntityListener.class)
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String eventName;
    private String eventLocation;
    private LocalDate eventDate;
    private LocalTime fromTime;
    private LocalTime endTime;
    private Integer numberOfTickets;
    private Integer bookedTickets;
    @CreatedDate
    private LocalDateTime createdAt;
    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL)
    private Set<Ticket> tickets;

    public Event() {
    }

    public Event(String eventName, String eventLocation, LocalDate eventDate, LocalTime fromTime,
                 LocalTime endTime, Integer numberOfTickets, Integer bookedTickets) {
        this.eventName = eventName;
        this.eventLocation = eventLocation;
        this.eventDate = eventDate;
        this.fromTime = fromTime;
        this.endTime = endTime;
        this.numberOfTickets = numberOfTickets;
        this.bookedTickets = bookedTickets;
    }

    public void setEventLocation(String eventLocation) {
        this.eventLocation = eventLocation;
    }

    public Integer getId() {
        return id;
    }

    public String getEventName() {
        return eventName;
    }

    public String getEventLocation() {
        return eventLocation;
    }

    public LocalDate getEventDate() {
        return eventDate;
    }

    public LocalTime getFromTime() {
        return fromTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public Integer getNumberOfTickets() {
        return numberOfTickets;
    }

    public Integer getBookedTickets() {
        return bookedTickets;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public Set<Ticket> getTickets() {
        return tickets;
    }

    public void setBookedTickets(Integer bookedTickets) {
        this.bookedTickets = bookedTickets;
    }

    public void setNumberOfTickets(Integer numberOfTickets) {
        this.numberOfTickets = numberOfTickets;
    }
}
