package com.movietickets.ticketbookingservice.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "Movies")
public class Movie {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Movie_Id")
    @Id
    private Long movieId;

    @Column(name="Movie_Name")
    private String movieName;
}
