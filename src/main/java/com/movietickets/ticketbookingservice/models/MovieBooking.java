package com.movietickets.ticketbookingservice.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "Movie_Bookings")
@IdClass(MovieBookingId.class)
public class MovieBooking {
    @Id
    @Column(name = "Username")
    private String userName;

    @Id
    @Column(name = "Movie_Id")
    private Long movieId;

    @Column(name = "Location")
    private String location;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    @Column(name = "Time")
    private String showTime;

    @Column(name = "No_Of_Seats")
    private int noOfSeats;
}
