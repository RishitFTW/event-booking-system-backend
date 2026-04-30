package com.eventbooking.show.mapper;

import com.eventbooking.event.model.Event;
import com.eventbooking.show.dto.EventDTO;
import com.eventbooking.show.dto.ShowResponseDTO;
import com.eventbooking.show.dto.VenueDTO;
import com.eventbooking.show.model.Show;
import com.eventbooking.venue.model.Venue;

public class mapper {
    public static ShowResponseDTO toShowDTO(Show show){
        ShowResponseDTO dto = new ShowResponseDTO();

        dto.setShowId(show.getShowId());

        // Event mapping
        Event event = show.getEvent();
        EventDTO eventDTO = new EventDTO();
        eventDTO.setEventId(event.getEventId());
        eventDTO.setName(event.getName());
        eventDTO.setType(event.getType());
        eventDTO.setLanguage(event.getLanguage());
        dto.setEvent(eventDTO);

        // Venue mapping
        Venue venue = show.getVenue();
        VenueDTO venueDTO = new VenueDTO();
        venueDTO.setVenueId(venue.getVenueId());
        venueDTO.setName(venue.getName());
        venueDTO.setCity(venue.getCity());
        venueDTO.setLocation(venue.getLocation());
        dto.setVenue(venueDTO);

        dto.setStartTime(show.getStartTime());
        dto.setEndTime(show.getEndTime());
        dto.setStatus(show.getStatus());

        return dto;
    }
}
