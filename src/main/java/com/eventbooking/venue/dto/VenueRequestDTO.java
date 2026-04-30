package com.eventbooking.venue.dto;

import lombok.Data;

@Data
public class VenueRequestDTO {
    private String location;
    private String name;
    private String city;
    private int capacity;
}