package com.eventbooking.booking.dto;

import lombok.Data;

import java.util.List;

@Data
public class BookingResponseDTO {
    private Integer bookingId;
    private Integer showId;
    private Integer userId;
    private double totalAmount;
    private String status;
    private List<String> bookedSeats;
}
