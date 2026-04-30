package com.eventbooking.event.service.impl;

import com.eventbooking.constants.AppConstants;
import com.eventbooking.event.dto.EventRequestDTO;
import com.eventbooking.event.dto.EventResponseDTO;
import com.eventbooking.event.mapper.mapper;
import com.eventbooking.event.model.Event;
import com.eventbooking.event.repository.EventRepository;
import com.eventbooking.exception.EventNotFoundException;
import com.eventbooking.exception.InvalidInputException;
import com.eventbooking.utils.AppUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class EventServiceImpl {

    private EventRepository eventRepository;

    public EventServiceImpl(EventRepository eventRepository){
        this.eventRepository=eventRepository;
    }

    public EventResponseDTO createEvent(EventRequestDTO eventDTO){

        // Validate name
        if (AppUtils.isNullOrEmpty(eventDTO.getName()))
            throw new InvalidInputException("NAME " + AppConstants.REQUIRED);

        // Validate type
        if (AppUtils.isNullOrEmpty(eventDTO.getType()))
            throw new InvalidInputException("TYPE " + AppConstants.REQUIRED);

        // Validate description
        if (AppUtils.isNullOrEmpty(eventDTO.getDescription()))
            throw new InvalidInputException("DESCRIPTION " + AppConstants.REQUIRED);

        // Validate language
        if (AppUtils.isNullOrEmpty(eventDTO.getLanguage()))
            throw new InvalidInputException("LANGUAGE " + AppConstants.REQUIRED);

        // Create entity
        Event event = new Event();
        event.setName(eventDTO.getName());
        event.setType(eventDTO.getType());
        event.setDescription(eventDTO.getDescription());
        event.setLanguage(eventDTO.getLanguage());

        // Save and return
        return mapper.toEventDTO(eventRepository.save(event));
    }

    public Page<EventResponseDTO> getEvents(String type, String language, int page, int size){
        try {
            if (page < 0)
                throw new InvalidInputException("PAGE " + AppConstants.INVALID_INPUT);

            if (size <= 0)
                throw new InvalidInputException("SIZE MUST BE GREATER THAN 0");

            Pageable pageable = PageRequest.of(page, size);

            Page<Event> eventPage = eventRepository.findWithFilters(type, language, pageable);

            return eventPage.map(mapper::toEventDTO);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public EventResponseDTO getEventById(Integer eventId){
        try {
            if (eventId == null || eventId <= 0)
                throw new InvalidInputException("EVENT ID " + AppConstants.INVALID_INPUT);

            Event event = eventRepository.findById(eventId)
                    .orElseThrow(() -> new EventNotFoundException("Event not found with ID: " + eventId));

            // Convert to DTO
            return mapper.toEventDTO(event);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
