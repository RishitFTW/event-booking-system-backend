package com.eventbooking.booking.dto;

import lombok.Data;

import java.util.List;

@Data
public class BookingRequestDTO {
    private Integer showId;
    private Integer userId;
    private List<SeatBookingDTO> seats;
}
