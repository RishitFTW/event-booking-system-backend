package com.eventbooking.show.dto;

import lombok.Data;

@Data
public class VenueDTO {
    private Integer venueId;
    private String name;
    private String city;
    private String location;
}