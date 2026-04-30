package com.eventbooking.event.service;

import com.eventbooking.event.dto.EventResponseDTO;
import org.springframework.data.domain.Page;

public interface EventService {
    public Page<EventResponseDTO> getEvents(String type, String language, int page, int size);
}
