package com.eventbooking.show.model;

import com.eventbooking.booking.model.Booking;
import com.eventbooking.event.model.Event;
import com.eventbooking.event_seat.model.EventSeat;
import com.eventbooking.venue.model.Venue;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@Table(name="shows")
public class Show {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer showId;

    @ManyToOne
    @JoinColumn(name="event_id")
    private Event event;

    @ManyToOne
    @JoinColumn(name="venue_id")
    private Venue venue;

    @OneToMany(mappedBy = "show")
    List<EventSeat> eventSeats;

    @OneToMany(mappedBy = "show")
    List<Booking> bookings = new ArrayList<>();

    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String status;

}
