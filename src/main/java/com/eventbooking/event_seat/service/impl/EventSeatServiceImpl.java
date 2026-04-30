package com.eventbooking.event_seat.service.impl;

import com.eventbooking.constants.AppConstants;
import com.eventbooking.event.repository.EventRepository;
import com.eventbooking.event_seat.dto.EventSeatRequestDTO;
import com.eventbooking.event_seat.dto.EventSeatResponseDTO;
import com.eventbooking.event_seat.mapper.mapper;
import com.eventbooking.event_seat.model.EventSeat;
import com.eventbooking.event_seat.repository.EventSeatRepository;
import com.eventbooking.event_seat.service.EventSeatService;
import com.eventbooking.exception.InvalidInputException;
import com.eventbooking.exception.ShowNotFoundException;
import com.eventbooking.show.model.Show;
import com.eventbooking.show.repository.ShowRepository;
import com.eventbooking.utils.AppUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EventSeatServiceImpl implements EventSeatService {

    private final EventSeatRepository eventSeatRepository;
    private final ShowRepository showRepository;

    public List<EventSeatResponseDTO> createSeats(Integer showId, List<EventSeatRequestDTO>seatDTOs){
        try {
            if (!AppUtils.isValidInteger(showId))
                throw new InvalidInputException("SHOW ID " + AppConstants.INVALID_INPUT);

            if (seatDTOs == null || seatDTOs.isEmpty())
                throw new InvalidInputException("SEAT LIST " + AppConstants.REQUIRED);

            Show show = showRepository.findById(showId)
                    .orElseThrow(() -> new ShowNotFoundException("Show not found"));

            List<EventSeat> eventSeats = new ArrayList<>();

            for(EventSeatRequestDTO dto:seatDTOs){
                if (AppUtils.isNullOrEmpty(dto.getSeatLabel()))
                    throw new InvalidInputException("SEAT LABEL REQUIRED");

                EventSeat seat = new EventSeat();
                seat.setShow(show);
                seat.setSeatLabel(dto.getSeatLabel());
                seat.setType(dto.getType());
                seat.setPrice(dto.getPrice());
                seat.setStatus("AVAILABLE");
                eventSeats.add(seat);
            }

            List<EventSeat> eventSeatLis = eventSeatRepository.saveAll(eventSeats);
            return eventSeatLis.stream()
                    .map(mapper::toEventSeatDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<EventSeatResponseDTO> getSeatsByShow(Integer showId){

        try {
            if (showId == null || showId <= 0)
                throw new InvalidInputException("SHOW ID " + AppConstants.INVALID_INPUT);

            // Check show exists (important)
            if (!showRepository.existsById(showId))
                throw new ShowNotFoundException("Show not found");

            List<EventSeat> seats = eventSeatRepository.findByShowShowId(showId);

            return seats.stream().map(mapper::toEventSeatDTO).collect(Collectors.toList());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
