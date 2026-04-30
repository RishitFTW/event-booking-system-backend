package com.eventbooking.event.mapper;

import com.eventbooking.event.dto.EventResponseDTO;
import com.eventbooking.event.model.Event;

public class mapper {
    public static EventResponseDTO toEventDTO(Event event){
        EventResponseDTO dto = new EventResponseDTO();
        dto.setEventId(event.getEventId());
        dto.setName(event.getName());
        dto.setType(event.getType());
        dto.setDescription(event.getDescription());
        dto.setLanguage(event.getLanguage());
        return dto;
    }
}
