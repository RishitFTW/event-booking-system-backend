package com.eventbooking.venue.controller;

import com.eventbooking.venue.dto.VenueRequestDTO;
import com.eventbooking.venue.dto.VenueResponseDTO;
import com.eventbooking.venue.model.Venue;
import com.eventbooking.venue.service.VenueService;
import com.eventbooking.venue.service.impl.VenueServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/venues")
public class VenueController {

    private final VenueService venueService;

    public VenueController(VenueServiceImpl venueService) {
        this.venueService = venueService;
    }

    @PostMapping
    public ResponseEntity<VenueResponseDTO> createVenue(@RequestBody VenueRequestDTO venueDTO){
        VenueResponseDTO venue = venueService.createVenue(venueDTO);
        return ResponseEntity.ok(venue);
    }

    @GetMapping("/{venueId}")
    public ResponseEntity<VenueResponseDTO> getVenueById(@PathVariable Integer venueId){
        VenueResponseDTO venue = venueService.getVenueById(venueId);
        return ResponseEntity.ok(venue);
    }
}
