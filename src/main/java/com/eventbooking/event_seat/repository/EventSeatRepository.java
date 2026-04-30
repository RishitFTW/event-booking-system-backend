package com.eventbooking.event_seat.repository;

import com.eventbooking.event_seat.dto.EventSeatResponseDTO;
import com.eventbooking.event_seat.model.EventSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventSeatRepository extends JpaRepository<EventSeat,Integer> {
    List<EventSeat> findByShowShowId(Integer showId);
}
