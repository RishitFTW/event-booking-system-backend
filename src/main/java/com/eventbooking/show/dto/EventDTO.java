package com.eventbooking.show.dto;

import lombok.Data;

@Data
public class EventDTO {
    private Integer eventId;
    private String name;
    private String type;
    private String language;
}
