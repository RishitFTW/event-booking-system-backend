package com.eventbooking.event.dto;

import lombok.Data;

@Data
public class EventRequestDTO {
    private String name;
    private String type;
    private String description;
    private String language;
}
