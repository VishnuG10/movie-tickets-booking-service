package com.movietickets.ticketbookingservice.repositories;

import com.movietickets.ticketbookingservice.models.NowShowing;
import com.movietickets.ticketbookingservice.models.NowShowingId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NowShowingRepository extends JpaRepository<NowShowing, NowShowingId> {
}
