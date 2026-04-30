package com.eventbooking.event_seat.service;

import com.eventbooking.event_seat.dto.EventSeatRequestDTO;
import com.eventbooking.event_seat.dto.EventSeatResponseDTO;

import java.util.List;

public interface EventSeatService {
    public List<EventSeatResponseDTO> createSeats(Integer showId, List<EventSeatRequestDTO>seatDTOs);
    public List<EventSeatResponseDTO> getSeatsByShow(Integer showId);
}
