package com.eventbooking.booking.controller;

import com.eventbooking.booking.dto.BookingRequestDTO;
import com.eventbooking.booking.dto.BookingResponseDTO;
import com.eventbooking.booking.service.BookingService;
import com.eventbooking.booking.service.impl.BookingServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingServiceImpl bookingService){
        this.bookingService = bookingService;
    }

    @PostMapping
    public ResponseEntity<BookingResponseDTO> createBooking(
            @RequestBody BookingRequestDTO bookingDTO
    ){
        BookingResponseDTO booking =
                bookingService.createBooking(bookingDTO);

        return ResponseEntity.ok(booking);
    }
}
