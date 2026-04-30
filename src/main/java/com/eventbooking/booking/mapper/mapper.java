package com.eventbooking.booking.mapper;

import com.eventbooking.booking.dto.BookingResponseDTO;
import com.eventbooking.booking.model.Booking;
import com.eventbooking.booking_details.model.BookingDetails;

import java.util.List;

public class mapper {
    public static BookingResponseDTO toBookingDTO(
            Booking booking,
            List<BookingDetails> bookingDetailsList
    ){
        BookingResponseDTO dto = new BookingResponseDTO();

        dto.setBookingId(booking.getBookingId());
        dto.setUserId(booking.getUser().getUserId());
        dto.setShowId(booking.getShow().getShowId());
        dto.setTotalAmount(booking.getTotalAmount());
        dto.setStatus(booking.getStatus());

        List<String> seats = bookingDetailsList.stream()
                .map(bd -> bd.getEventSeat().getSeatLabel())
                .toList();

        dto.setBookedSeats(seats);

        return dto;
    }
}
