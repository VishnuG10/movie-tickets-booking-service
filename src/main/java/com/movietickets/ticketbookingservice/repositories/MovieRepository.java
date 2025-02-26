package com.movietickets.ticketbookingservice.repositories;

import com.movietickets.ticketbookingservice.models.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {
}
