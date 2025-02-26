package com.movietickets.ticketbookingservice.models;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalTime;
import java.util.Objects;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NowShowingId implements Serializable {
    private Long movieId;
    private String location;
    private String showTime;
}

