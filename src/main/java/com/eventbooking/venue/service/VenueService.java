package com.eventbooking.venue.service;

import com.eventbooking.venue.dto.VenueRequestDTO;
import com.eventbooking.venue.dto.VenueResponseDTO;

public interface VenueService {
    public VenueResponseDTO createVenue(VenueRequestDTO venueDTO);
    public VenueResponseDTO getVenueById(Integer venueId);
}
