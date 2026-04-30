package com.eventbooking.event.repository;

import com.eventbooking.event.model.Event;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface EventRepository extends JpaRepository<Event,Integer> {
    @Query("""
        SELECT e FROM Event e
        WHERE (:type IS NULL OR e.type = :type)
        AND (:language IS NULL OR e.language = :language)
    """)
    Page<Event> findWithFilters(
            @Param("type") String type,
            @Param("language") String language,
            Pageable pageable
    );
}
