package com.movietickets.ticketbookingservice.services;

import com.movietickets.ticketbookingservice.exceptions.DuplicateNowShowingException;
import com.movietickets.ticketbookingservice.exceptions.MovieDoesNotExistException;
import com.movietickets.ticketbookingservice.exceptions.NowShowingDoesNotExistException;
import com.movietickets.ticketbookingservice.models.Movie;
import com.movietickets.ticketbookingservice.models.NowShowing;
import com.movietickets.ticketbookingservice.models.NowShowingId;
import com.movietickets.ticketbookingservice.repositories.MovieRepository;
import com.movietickets.ticketbookingservice.repositories.NowShowingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NowShowingService {

    @Autowired
    private NowShowingRepository nowShowingRepository;

    @Autowired
    private MovieRepository movieRepository;
    public NowShowing addNowShowing(NowShowing nowShowing){
        NowShowingId nowShowingId=new NowShowingId(nowShowing.getMovieId(),nowShowing.getLocation(),nowShowing.getShowTime());
        Movie movie= movieRepository.findById(nowShowing.getMovieId()).orElse(null);
        if(movie!=null){
            if(nowShowingRepository.findById(nowShowingId).isEmpty()) {
                nowShowing.setMovies(movie);
                return nowShowingRepository.save(nowShowing);
            }
            else {
                throw  new DuplicateNowShowingException("Movie already showing at given location and time.");
            }
        }
        else {
            throw new MovieDoesNotExistException("Movie does not exist.");
        }
    }
    public NowShowing getNowShowing(Long movieId, String location, String showTime) {
        NowShowingId nowShowingId = new NowShowingId(movieId,location,showTime);
        NowShowing nowShowing= nowShowingRepository.findById(nowShowingId).orElse(null);
        if(movieRepository.findById(movieId).isEmpty()){
            throw new MovieDoesNotExistException("Movie does not exist.");
        }
        else if(nowShowing!=null) {
            return nowShowing;
        }
        else {
            throw new NowShowingDoesNotExistException("Movie not Showing at given location and time.");
        }
    }

    public NowShowing updateNowShowing(Long movieId, String location, String showTime, String updatedLocation, String updatedShowTime) {
        NowShowingId nowShowingId=new NowShowingId(movieId,location,showTime);
        NowShowingId nowShowingId1=new NowShowingId(movieId,updatedLocation,updatedShowTime);
        Movie movie= movieRepository.findById(movieId).orElse(null);
        if(movie!=null){
            NowShowing nowShowing=nowShowingRepository.findById(nowShowingId).orElse(null);
            NowShowing nowShowing1=nowShowingRepository.findById(nowShowingId1).orElse(null);
            if(nowShowing!=null && nowShowing1==null) {
                nowShowingRepository.deleteById(nowShowingId);
                nowShowing.setMovies(movie);
                nowShowing.setMovieId(movieId);
                nowShowing.setShowTime(updatedShowTime);
                nowShowing.setLocation(updatedLocation);
                return nowShowingRepository.save(nowShowing);
            }
            else if (nowShowing != null) {
                throw new NowShowingDoesNotExistException("Movie not Showing at given location and time.");
            }
            else {
                throw new DuplicateNowShowingException("Movie already showing at given location and time.");
            }
        }
        else {
            throw new MovieDoesNotExistException("Movie does not exist.");
        }
    }

    public void deleteNowShowing(Long movieId, String location, String showTime) {
        NowShowingId nowShowingId=new NowShowingId(movieId,location,showTime);
        if(movieRepository.findById(movieId).isEmpty()){
            throw new MovieDoesNotExistException("Movie does not exist.");
        }
        else if(nowShowingRepository.findById(nowShowingId).isPresent()) {
            nowShowingRepository.deleteById(nowShowingId);
        }
        else {
            throw new NowShowingDoesNotExistException("Movie not Showing at given location and time.");
        }
    }

    public List<NowShowing> getAllNowShowing() {
        if(!nowShowingRepository.findAll().isEmpty()){
            return nowShowingRepository.findAll();
        }
        else {
            throw new NowShowingDoesNotExistException("No movies showing currently.");
        }
    }
}
