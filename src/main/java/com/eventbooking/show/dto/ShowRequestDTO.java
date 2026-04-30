package com.eventbooking.show.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ShowRequestDTO {
    private Integer eventId;
    private Integer venueId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
}
