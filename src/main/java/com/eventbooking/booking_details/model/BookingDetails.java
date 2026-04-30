package com.eventbooking.booking_details.model;

import com.eventbooking.booking.model.Booking;
import com.eventbooking.event_seat.model.EventSeat;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@Table(name = "booking_details")
public class BookingDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Many tickets belong to one booking
    @ManyToOne
    @JoinColumn(name = "booking_id")
    private Booking booking;

    // Each ticket maps to a seat
    @ManyToOne
    @JoinColumn(name = "event_seat_id")
    private EventSeat eventSeat;
    private String seatlabel;
    private Boolean isValid = true;

    private String govtIdType;
    private String govtId;

    @CreationTimestamp
    private LocalDateTime createdAt;
}