package com.eventbooking.venue.mapper;

import com.eventbooking.venue.dto.VenueRequestDTO;
import com.eventbooking.venue.dto.VenueResponseDTO;
import com.eventbooking.venue.model.Venue;

public class mapper {
    public static VenueResponseDTO toVenueDTO(Venue venue){
        VenueResponseDTO venueResponseDTO = new VenueResponseDTO();
        venueResponseDTO.setVenueId(venue.getVenueId());
        venueResponseDTO.setCity(venue.getCity());
        venueResponseDTO.setName(venue.getName());
        venueResponseDTO.setCapacity(venue.getCapacity());
        venueResponseDTO.setLocation(venue.getLocation());
        venueResponseDTO.setCreatedAt(venue.getCreatedAt());
        return venueResponseDTO;
    }
}
