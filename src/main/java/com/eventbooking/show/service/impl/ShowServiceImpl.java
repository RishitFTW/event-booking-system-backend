package com.eventbooking.show.service.impl;

import com.eventbooking.constants.AppConstants;
import com.eventbooking.event.model.Event;
import com.eventbooking.event.repository.EventRepository;
import com.eventbooking.exception.EventNotFoundException;
import com.eventbooking.exception.InvalidInputException;
import com.eventbooking.exception.ShowNotFoundException;
import com.eventbooking.exception.VenueNotFoundException;
import com.eventbooking.show.dto.ShowRequestDTO;
import com.eventbooking.show.dto.ShowResponseDTO;
import com.eventbooking.show.mapper.mapper;
import com.eventbooking.show.model.Show;
import com.eventbooking.show.repository.ShowRepository;
import com.eventbooking.show.service.ShowService;
import com.eventbooking.utils.AppUtils;
import com.eventbooking.venue.model.Venue;
import com.eventbooking.venue.repository.VenueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ShowServiceImpl implements ShowService {
    private final ShowRepository showRepository;
    private final EventRepository eventRepository;
    private final VenueRepository venueRepository;

    public ShowResponseDTO createShow(ShowRequestDTO showDTO){
        try {
            // Validate eventId
            if (!AppUtils.isValidInteger(showDTO.getEventId()))
                throw new InvalidInputException("EVENT ID " + AppConstants.INVALID_INPUT);

            // Validate venueId
            if (!AppUtils.isValidInteger(showDTO.getVenueId()))
                throw new InvalidInputException("VENUE ID " + AppConstants.INVALID_INPUT);

            // Validate time
            if (AppUtils.isNullOrEmpty(String.valueOf(showDTO.getStartTime())) ||
                    AppUtils.isNullOrEmpty(String.valueOf(showDTO.getEndTime())))
                throw new InvalidInputException("START/END TIME " + AppConstants.REQUIRED);

            if (showDTO.getEndTime().isBefore(showDTO.getStartTime()))
                throw new InvalidInputException("END TIME MUST BE AFTER START TIME");

            // Fetch Event
            Event event = eventRepository.findById(showDTO.getEventId())
                    .orElseThrow(() -> new EventNotFoundException("Event not found"));

            // Fetch Venue
            Venue venue = venueRepository.findById(showDTO.getVenueId())
                    .orElseThrow(() -> new VenueNotFoundException("Venue not found"));

            // Create Show
            Show show = new Show();
            show.setEvent(event);
            show.setVenue(venue);
            show.setStartTime(showDTO.getStartTime());
            show.setEndTime(showDTO.getEndTime());
            show.setStatus("SCHEDULED");

            return mapper.toShowDTO(showRepository.save(show));

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Page<ShowResponseDTO> getShows(Integer eventId, Integer venueId, String city,
                                          String status, int page, int size){
        try {
            Pageable pageable = PageRequest.of(page,size);
            Page<Show> shows = showRepository.findWithFilters(
                    eventId, venueId, city, status, pageable
            );
            return shows.map(mapper::toShowDTO);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public ShowResponseDTO getShowById(Integer showId){

        try {
            if (showId == null || showId <= 0)
                throw new InvalidInputException("SHOW ID " + AppConstants.INVALID_INPUT);

            Show show = showRepository.findByIdWithDetails(showId)
                    .orElseThrow(() -> new ShowNotFoundException("Show not found"));

            return mapper.toShowDTO(show);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
