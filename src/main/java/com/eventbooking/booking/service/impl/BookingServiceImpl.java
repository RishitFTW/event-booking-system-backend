package com.eventbooking.booking.service.impl;

import com.eventbooking.booking.dto.BookingRequestDTO;
import com.eventbooking.booking.dto.BookingResponseDTO;
import com.eventbooking.booking.dto.SeatBookingDTO;
import com.eventbooking.booking.mapper.mapper;
import com.eventbooking.booking.model.Booking;
import com.eventbooking.booking.repository.BookingRepository;
import com.eventbooking.booking.service.BookingService;
import com.eventbooking.booking_details.model.BookingDetails;
import com.eventbooking.booking_details.repository.BookingDetailsRepository;
import com.eventbooking.constants.AppConstants;
import com.eventbooking.event_seat.model.EventSeat;
import com.eventbooking.event_seat.repository.EventSeatRepository;
import com.eventbooking.exception.SeatNotFoundException;
import com.eventbooking.exception.InvalidInputException;
import com.eventbooking.exception.ShowNotFoundException;
import com.eventbooking.exception.UserNotFoundException;
import com.eventbooking.show.model.Show;
import com.eventbooking.show.repository.ShowRepository;
import com.eventbooking.user.model.User;
import com.eventbooking.user.repository.UserRepository;
import com.eventbooking.utils.AppUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final ShowRepository showRepository;
    private final EventSeatRepository eventSeatRepository;
    private final UserRepository userRepository;
    private final BookingDetailsRepository bookingDetailsRepository;

    public BookingResponseDTO createBooking(BookingRequestDTO bookingDTO){
        try {
            if (!AppUtils.isValidInteger(bookingDTO.getShowId()))
                throw new InvalidInputException("SHOW ID " + AppConstants.INVALID_INPUT);

            if (!AppUtils.isValidInteger(bookingDTO.getUserId()))
                throw new InvalidInputException("USER ID " + AppConstants.INVALID_INPUT);

            if (bookingDTO.getSeats() == null || bookingDTO.getSeats().isEmpty())
                throw new InvalidInputException("SEATS " + AppConstants.REQUIRED);

            User user = userRepository.findById(bookingDTO.getUserId())
                    .orElseThrow(() -> new UserNotFoundException("User not found"));

            Show show = showRepository.findById(bookingDTO.getShowId())
                    .orElseThrow(() -> new ShowNotFoundException("Show not found"));

            double totalAmount = 0;

            List<EventSeat> seatsToBook = new ArrayList<>();
            List<BookingDetails> bookingDetailsList = new ArrayList<>();

            for (SeatBookingDTO seatDTO : bookingDTO.getSeats()) {

                EventSeat seat = eventSeatRepository.findById(seatDTO.getSeatId())
                        .orElseThrow(() -> new SeatNotFoundException("Seat not found"));

                // Validate seat belongs to show
                if (!seat.getShow().getShowId().equals(show.getShowId()))
                    throw new InvalidInputException("Seat does not belong to show");

                // Check availability
                if (!seat.getStatus().equals("AVAILABLE"))
                    throw new InvalidInputException("Seat already booked: " + seat.getSeatLabel());

                totalAmount += seat.getPrice();
                seatsToBook.add(seat);

                BookingDetails bd = new BookingDetails();
                bd.setEventSeat(seat);
                bd.setGovtId(seatDTO.getGovtId());
                bd.setGovtIdType(seatDTO.getGovtIdType());
                bd.setSeatlabel(seat.getSeatLabel());

                bookingDetailsList.add(bd);

            }

            // Create Booking
            Booking booking = new Booking();
            booking.setUser(user);
            booking.setShow(show);
            booking.setTotalAmount(totalAmount);
            booking.setStatus("CONFIRMED");

            Booking savedBooking = bookingRepository.save(booking);

            // Attach booking to tickets
            for (BookingDetails bd : bookingDetailsList) {
                bd.setBooking(savedBooking);
            }

            bookingDetailsRepository.saveAll(bookingDetailsList);

            // Update seat status
            for (EventSeat seat : seatsToBook) {
                seat.setStatus("BOOKED");
            }

            eventSeatRepository.saveAll(seatsToBook);

            return mapper.toBookingDTO(savedBooking, bookingDetailsList);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
