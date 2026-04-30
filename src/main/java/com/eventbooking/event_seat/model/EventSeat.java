package com.eventbooking.event_seat.model;

import com.eventbooking.booking_details.model.BookingDetails;
import com.eventbooking.show.model.Show;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@Table(name="event_seats")
public class EventSeat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer eventSeatId;

    @ManyToOne
    @JoinColumn(name="show_id")
    private Show show;

    @OneToMany(mappedBy = "eventSeat")
    List<BookingDetails> bookingDetailsList = new ArrayList<>();

    private String seatLabel;
    private String type;
    private double price;
    private String status;

}