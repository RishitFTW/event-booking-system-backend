package com.eventbooking.show.repository;

import com.eventbooking.show.model.Show;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ShowRepository extends JpaRepository<Show,Integer> {
    @Query("""
        SELECT s FROM Show s
        JOIN s.venue v
        WHERE (:eventId IS NULL OR s.event.eventId = :eventId)
        AND (:venueId IS NULL OR v.venueId = :venueId)
        AND (:city IS NULL OR v.city = city)
        AND (:status IS NULL OR s.status = status)
    """)
    Page<Show> findWithFilters(
            @Param("eventId") Integer eventId,
            @Param("venueId") Integer venueId,
            @Param("city") String city,
            @Param("status") String status,
            Pageable pageable
    );

    @Query("""
        SELECT s FROM Show s
        JOIN FETCH s.event
        JOIN FETCH s.venue
        WHERE s.showId = :id
    """)
    Optional<Show> findByIdWithDetails(@Param("id") Integer id);
}
