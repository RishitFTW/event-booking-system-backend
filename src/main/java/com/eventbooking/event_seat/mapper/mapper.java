package com.eventbooking.event_seat.mapper;

import com.eventbooking.event_seat.dto.EventSeatResponseDTO;
import com.eventbooking.event_seat.model.EventSeat;

public class mapper {
    public static EventSeatResponseDTO toEventSeatDTO(EventSeat seat){
        EventSeatResponseDTO dto = new EventSeatResponseDTO();

        dto.setEventSeatId(seat.getEventSeatId());
        dto.setShowId(seat.getShow().getShowId());
        dto.setSeatLabel(seat.getSeatLabel());
        dto.setType(seat.getType());
        dto.setPrice(seat.getPrice());
        dto.setStatus(seat.getStatus());

        return dto;
    }
}
