package com.eventbooking.event_seat.controller;

import com.eventbooking.event_seat.dto.EventSeatRequestDTO;
import com.eventbooking.event_seat.dto.EventSeatResponseDTO;
import com.eventbooking.event_seat.model.EventSeat;
import com.eventbooking.event_seat.service.EventSeatService;
import com.eventbooking.event_seat.service.impl.EventSeatServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/event-seats")
public class EventSeatController {

    private final EventSeatService eventSeatService;

    public EventSeatController(EventSeatServiceImpl eventSeatService){
        this.eventSeatService=eventSeatService;
    }

    //creating seats for a show
    @PostMapping("/{showId}/seats")
    public ResponseEntity<List<EventSeatResponseDTO>> createSeats(@PathVariable Integer showId,
                                                                  @RequestBody List<EventSeatRequestDTO> seatDTOs){
        List<EventSeatResponseDTO> seats =
                eventSeatService.createSeats(showId, seatDTOs);
        return ResponseEntity.ok(seats);
    }

    // get all seats of a particular show
    @GetMapping("/{showId}/seats")
    public ResponseEntity<List<EventSeatResponseDTO>> getSeatsByShow(
            @PathVariable Integer showId
    ){
        List<EventSeatResponseDTO> seats =
                eventSeatService.getSeatsByShow(showId);

        return ResponseEntity.ok(seats);
    }
}
