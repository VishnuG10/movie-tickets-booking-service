package com.movietickets.ticketbookingservice.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "Movies_Now_Showing")
@IdClass(NowShowingId.class)
public class NowShowing {
    @Id
    private Long movieId;

    @JsonIgnore
    @ManyToOne
    @MapsId
    @JoinColumn(name = "MovieId", referencedColumnName = "Movie_Id")
    private Movie movies;

    @Id
    @Column(name = "Location")
    private String  location;

    @Id
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    @Column(name = "Time")
    private String showTime;

}
