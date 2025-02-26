package com.movietickets.ticketbookingservice.services;

import com.movietickets.ticketbookingservice.exceptions.*;
import com.movietickets.ticketbookingservice.models.Movie;
import com.movietickets.ticketbookingservice.models.NowShowing;
import com.movietickets.ticketbookingservice.repositories.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;
    @Autowired
    private NowShowingService nowShowingService;

    public Movie addMovie(Movie movie) {
        Movie fetchedMovie=movieRepository.findById(movie.getMovieId()).orElse(null);
        if(fetchedMovie!=null){
            throw new MovieExistsException("Movie already exists.");
        }
        else {
            return movieRepository.save(movie);
        }
    }

    public List<Movie> getAllMovies() {
        if(!movieRepository.findAll().isEmpty()){
            return movieRepository.findAll();
        }
        else {
            throw new MovieDoesNotExistException("No movies found.");
        }
    }

    public void deleteMovie(Long movieId) {
        Movie movie=movieRepository.findById(movieId).orElse(null);
        for(NowShowing n:nowShowingService.getAllNowShowing()){
            if (Objects.equals(n.getMovieId(), movieId))
                throw new MovieShowingException("Cannot delete movie as it is showing.");
        }
        if(movie ==null){
            throw new MovieDoesNotExistException("Movie not found.");
        }
        else{
            movieRepository.delete(movie);
        }
    }

    public Movie updateName(Long movieId, String updatedName) {
        Movie fetchedMovie=movieRepository.findById(movieId).orElse(null);
        if(fetchedMovie!=null){
            fetchedMovie.setMovieName(updatedName);
            return movieRepository.save(fetchedMovie);
        }
        else {
            throw new MovieDoesNotExistException("Movie not found.");
        }
    }
}
