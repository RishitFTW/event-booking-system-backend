package com.eventbooking.event_seat.dto;

import lombok.Data;

@Data
public class EventSeatRequestDTO {
    private String seatLabel;
    private String type;
    private double price;
}
