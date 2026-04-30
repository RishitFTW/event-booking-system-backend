package com.eventbooking.show.controller;

import com.eventbooking.show.dto.ShowRequestDTO;
import com.eventbooking.show.dto.ShowResponseDTO;
import com.eventbooking.show.model.Show;
import com.eventbooking.show.service.ShowService;
import com.eventbooking.show.service.impl.ShowServiceImpl;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/shows")
public class ShowController {
    private final ShowService showService;
    public ShowController(ShowServiceImpl showService){
        this.showService=showService;
    }
    @PostMapping
    public ResponseEntity<ShowResponseDTO> createShow(@RequestBody ShowRequestDTO showDTO){
        ShowResponseDTO show = showService.createShow(showDTO);
        return ResponseEntity.ok(show);
    }

    @GetMapping
    public ResponseEntity<Page<ShowResponseDTO>> getShows(
            @RequestParam(required = false) Integer event_id,
            @RequestParam(required = false) Integer venue_id,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Page<ShowResponseDTO> shows =
                showService.getShows(event_id, venue_id, city, status, page, size);

        return ResponseEntity.ok(shows);
    }

    @GetMapping("/{showId}")
    public ResponseEntity<ShowResponseDTO> getShowById(@PathVariable Integer showId){
        ShowResponseDTO show = showService.getShowById(showId);
        return ResponseEntity.ok(show);
    }
}
