package com.eventbooking.venue.service.impl;

import com.eventbooking.constants.AppConstants;
import com.eventbooking.exception.InvalidInputException;
import com.eventbooking.exception.VenueNotFoundException;
import com.eventbooking.utils.AppUtils;
import com.eventbooking.venue.dto.VenueRequestDTO;
import com.eventbooking.venue.dto.VenueResponseDTO;
import com.eventbooking.venue.mapper.mapper;
import com.eventbooking.venue.model.Venue;
import com.eventbooking.venue.repository.VenueRepository;
import com.eventbooking.venue.service.VenueService;
import org.springframework.stereotype.Service;

@Service
public class VenueServiceImpl implements VenueService {

    private final VenueRepository venueRepository;

    public VenueServiceImpl(VenueRepository venueRepository){
        this.venueRepository=venueRepository;
    }

    public VenueResponseDTO createVenue(VenueRequestDTO venueDTO){
        try {

            // Validate name
            if (AppUtils.isNullOrEmpty(venueDTO.getName()))
                throw new InvalidInputException("NAME " + AppConstants.REQUIRED);

            // Validate location
            if (AppUtils.isNullOrEmpty(venueDTO.getLocation()))
                throw new InvalidInputException("LOCATION " + AppConstants.REQUIRED);

            // Validate city
            if (AppUtils.isNullOrEmpty(venueDTO.getCity()))
                throw new InvalidInputException("CITY " + AppConstants.REQUIRED);

            // Validate capacity
            if (venueDTO.getCapacity() <= 0)
                throw new InvalidInputException("CAPACITY MUST BE GREATER THAN 0");

            // Create entity
            Venue venue = new Venue();
            venue.setName(venueDTO.getName());
            venue.setLocation(venueDTO.getLocation());
            venue.setCity(venueDTO.getCity());
            venue.setCapacity(venueDTO.getCapacity());

            return mapper.toVenueDTO(venueRepository.save(venue));

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public VenueResponseDTO getVenueById(Integer venueId){

        // Validate ID
        if (venueId == null || venueId <= 0) {
            throw new InvalidInputException("VENUE ID " + AppConstants.INVALID_INPUT);
        }

        // Fetch from DB
        Venue venue = venueRepository.findById(venueId)
                .orElseThrow(() -> new VenueNotFoundException("Venue not found with ID: " + venueId));

        // Convert to DTO
        return mapper.toVenueDTO(venue);
    }
}
