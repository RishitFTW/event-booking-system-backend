package com.eventbooking.show.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ShowResponseDTO {
    private Integer showId;
    private EventDTO event;
    private VenueDTO venue;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String status;
}
