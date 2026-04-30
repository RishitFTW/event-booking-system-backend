package com.eventbooking.event.dto;

import lombok.Data;

@Data
public class EventResponseDTO {
    private Integer eventId;
    private String name;
    private String type;
    private String description;
    private String language;
}
