package com.eventbooking.booking_details.repository;

import com.eventbooking.booking_details.model.BookingDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingDetailsRepository extends JpaRepository<BookingDetails,Integer> {
}
