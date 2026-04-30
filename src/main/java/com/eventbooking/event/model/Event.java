package com.eventbooking.event.model;

import com.eventbooking.show.model.Show;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@Entity
@Table(name="events")
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int eventId;
    private String name;
    private String type;
    private String description;
    private String language;
    @OneToMany(mappedBy = "event")
    List<Show> shows= new ArrayList<>();
}
