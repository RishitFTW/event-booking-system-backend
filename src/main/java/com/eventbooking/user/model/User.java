package com.eventbooking.user.model;

import com.eventbooking.booking.model.Booking;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@Entity
@Table(name="users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer userId;

    @OneToMany(mappedBy = "user")
    List<Booking> bookings = new ArrayList<>();

    private String role;
    private String name;
    private String email;
    private String password;
    private String phn;
    @CreationTimestamp
    private LocalDateTime createdAt;
    private String referralCode;

}
