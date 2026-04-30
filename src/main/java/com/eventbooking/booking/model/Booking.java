package com.eventbooking.booking.model;

import com.eventbooking.booking_details.model.BookingDetails;
import com.eventbooking.show.model.Show;
import com.eventbooking.user.model.User;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Table(name="bookings")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer bookingId;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "show_id")
    private Show show;

    @OneToMany(mappedBy = "booking")
    List<BookingDetails> bookingDetailsList = new ArrayList<>();

    private double totalAmount;
    private String status;
    @CreationTimestamp
    LocalDateTime created_at;
}
