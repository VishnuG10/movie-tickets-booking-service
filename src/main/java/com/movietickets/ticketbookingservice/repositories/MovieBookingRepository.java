package com.movietickets.ticketbookingservice.repositories;

import com.movietickets.ticketbookingservice.models.MovieBooking;
import com.movietickets.ticketbookingservice.models.MovieBookingId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MovieBookingRepository extends JpaRepository<MovieBooking, MovieBookingId> {
}
