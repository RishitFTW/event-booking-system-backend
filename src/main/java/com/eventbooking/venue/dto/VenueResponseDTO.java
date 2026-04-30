package com.eventbooking.venue.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class VenueResponseDTO {
    private Integer venueId;
    private String name;
    private String location;
    private String city;
    private int capacity;
    private LocalDateTime createdAt;
}