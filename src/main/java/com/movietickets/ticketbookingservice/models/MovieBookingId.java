package com.movietickets.ticketbookingservice.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MovieBookingId implements Serializable {
    private String userName;
    private Long movieId;
}
