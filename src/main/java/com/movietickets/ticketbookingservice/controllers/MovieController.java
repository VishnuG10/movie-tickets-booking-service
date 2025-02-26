package com.movietickets.ticketbookingservice.controllers;

import com.movietickets.ticketbookingservice.dtos.ResponseWrapper;
import com.movietickets.ticketbookingservice.exceptions.*;
import com.movietickets.ticketbookingservice.models.Movie;
import com.movietickets.ticketbookingservice.models.MovieBooking;
import com.movietickets.ticketbookingservice.services.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {
    @Autowired
    private MovieService movieService;
    @PostMapping("/addMovie")
    public ResponseEntity<ResponseWrapper<?>> addMovie(@RequestBody Movie movie) {
        try {
            Movie savedMovie = movieService.addMovie(movie);
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseWrapper<>(savedMovie
                    ));
        }
        catch (MovieExistsException e){
            return ResponseEntity.status(HttpStatus.GATEWAY_TIMEOUT)
                    .body(new ResponseWrapper<>(e.getMessage()));
        }
    }

    @GetMapping("/getAllMovies")
    public ResponseEntity<ResponseWrapper<?>> getAllMovies(){
        try{
            List<Movie> fetchedMovies=movieService.getAllMovies();
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseWrapper<>(fetchedMovies));
        }
        catch (MovieDoesNotExistException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ResponseWrapper<>(e.getMessage()));
        }
    }

    @PutMapping("/updateMovieName")
    public ResponseEntity<ResponseWrapper<?>> updeteMovieName(@RequestParam Long movieId, @RequestParam String updatedName){
        try{
            Movie movie=movieService.updateName(movieId,updatedName);
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseWrapper<>(movie));
        }
        catch (MovieDoesNotExistException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ResponseWrapper<>(e.getMessage()));
        }
    }
    @DeleteMapping("/deleteMovie")
    public ResponseEntity<ResponseWrapper<?>> deleteMovie(@RequestParam Long movieId){
        try{
            movieService.deleteMovie(movieId);
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseWrapper<>("Movie deleted."));
        }
        catch(MovieDoesNotExistException e){
            return ResponseEntity.status(HttpStatus.GATEWAY_TIMEOUT)
                    .body(new ResponseWrapper<>(e.getMessage()));
        }
        catch (MovieShowingException e){
            return ResponseEntity.status(HttpStatus.GATEWAY_TIMEOUT)
                    .body(new ResponseWrapper<>(e.getMessage()));
        }
    }
}
