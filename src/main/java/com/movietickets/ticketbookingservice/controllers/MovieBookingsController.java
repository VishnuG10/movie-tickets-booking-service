package com.movietickets.ticketbookingservice.controllers;

import com.movietickets.ticketbookingservice.dtos.ResponseWrapper;
import com.movietickets.ticketbookingservice.exceptions.BookingExistsException;
import com.movietickets.ticketbookingservice.exceptions.MovieDoesNotExistException;
import com.movietickets.ticketbookingservice.exceptions.NowShowingDoesNotExistException;
import com.movietickets.ticketbookingservice.exceptions.UserDoesNotExistException;
import com.movietickets.ticketbookingservice.models.MovieBooking;
import com.movietickets.ticketbookingservice.services.MovieBookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ticketBookings")
public class MovieBookingsController {
    @Autowired
    private MovieBookingService movieBookingService;
    @PostMapping("/bookTickets")
    public ResponseEntity<ResponseWrapper<?>> bookTickets(@RequestBody MovieBooking movieBooking) {
        try {
            MovieBooking savedMovieBooking = movieBookingService.bookTickets(movieBooking);
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseWrapper<>(savedMovieBooking
                    ));
            }
        catch (NowShowingDoesNotExistException e){
            return ResponseEntity.status(HttpStatus.GATEWAY_TIMEOUT)
                    .body(new ResponseWrapper<>(e.getMessage()));
        }
        catch (UserDoesNotExistException e){
            return ResponseEntity.status(HttpStatus.GATEWAY_TIMEOUT)
                    .body(new ResponseWrapper<>(e.getMessage()));
        }
        catch (BookingExistsException e){
            return ResponseEntity.status(HttpStatus.GATEWAY_TIMEOUT)
                    .body(new ResponseWrapper<>(e.getMessage()));
        }
        catch (MovieDoesNotExistException e){
            return ResponseEntity.status(HttpStatus.GATEWAY_TIMEOUT)
                    .body(new ResponseWrapper<>(e.getMessage()));
        }
    }

    @GetMapping("/getAllBookings")
    public ResponseEntity<ResponseWrapper<?>> getAllBookings(){
        try{
            List<MovieBooking> fetchedUsers=movieBookingService.getAllBookings();
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseWrapper<>(fetchedUsers));
        }
        catch (NowShowingDoesNotExistException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ResponseWrapper<>(e.getMessage()));
        }
    }

    @DeleteMapping("/cancelTickets")
    public ResponseEntity<ResponseWrapper<?>> cancelTickets(@RequestParam String userName, @RequestParam Long movieId){
        try{
            movieBookingService.cancelTickets(userName,movieId);
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseWrapper<>("Tickets canceled."));
        }
        catch(NowShowingDoesNotExistException e){
            return ResponseEntity.status(HttpStatus.GATEWAY_TIMEOUT)
                    .body(new ResponseWrapper<>(e.getMessage()));
        }
    }
}