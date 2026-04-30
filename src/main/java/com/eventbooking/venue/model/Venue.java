package com.eventbooking.venue.model;

import com.eventbooking.show.model.Show;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@NoArgsConstructor
@Data
@Table(name="venues")
public class Venue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer venueId;
    private String location;
    private String name;
    private String city;
    private int capacity;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @OneToMany(mappedBy = "venue")
    List<Show> shows;

}
