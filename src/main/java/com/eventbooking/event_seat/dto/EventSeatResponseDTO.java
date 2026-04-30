package com.eventbooking.event_seat.dto;

import lombok.Data;

@Data
public class EventSeatResponseDTO {
    private Integer eventSeatId;
    private Integer showId;
    private String seatLabel;
    private String type;
    private double price;
    private String status;
}