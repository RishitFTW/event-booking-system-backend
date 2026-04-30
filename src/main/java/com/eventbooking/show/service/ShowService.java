package com.eventbooking.show.service;

import com.eventbooking.show.dto.ShowRequestDTO;
import com.eventbooking.show.dto.ShowResponseDTO;
import org.springframework.data.domain.Page;

public interface ShowService {
    public ShowResponseDTO createShow(ShowRequestDTO showDTO);
    public Page<ShowResponseDTO>getShows(Integer event_id, Integer venue_id, String city,
                                         String status, int page, int size);
    public ShowResponseDTO getShowById(Integer showId);
}
