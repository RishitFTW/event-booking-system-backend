package com.eventbooking.event.controller;

import com.eventbooking.event.dto.EventRequestDTO;
import com.eventbooking.event.dto.EventResponseDTO;
import com.eventbooking.event.service.impl.EventServiceImpl;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private EventServiceImpl eventService;

    public EventController(EventServiceImpl eventService){
        this.eventService = eventService;
    }

    @PostMapping
    public ResponseEntity<EventResponseDTO> createEvent(@RequestBody EventRequestDTO eventDTO){
        EventResponseDTO event = eventService.createEvent(eventDTO);
        return ResponseEntity.ok(event);
    }

    @GetMapping
    public ResponseEntity<Page<EventResponseDTO>> getEvents(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String language,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Page<EventResponseDTO> events = eventService.getEvents(type, language, page, size);
        return ResponseEntity.ok(events);
    }

    @GetMapping("/{eventId}")
    public ResponseEntity<EventResponseDTO> getEventById(@PathVariable Integer eventId){
        EventResponseDTO event = eventService.getEventById(eventId);
        return ResponseEntity.ok(event);
    }
}
