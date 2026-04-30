package com.eventbooking.booking.service;

import com.eventbooking.booking.dto.BookingRequestDTO;
import com.eventbooking.booking.dto.BookingResponseDTO;

public interface BookingService {
    public BookingResponseDTO createBooking(BookingRequestDTO bookingDTO);
}
