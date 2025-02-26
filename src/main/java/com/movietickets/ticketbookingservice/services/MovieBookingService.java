package com.movietickets.ticketbookingservice.services;

import com.movietickets.ticketbookingservice.exceptions.BookingExistsException;
import com.movietickets.ticketbookingservice.exceptions.MovieDoesNotExistException;
import com.movietickets.ticketbookingservice.exceptions.NowShowingDoesNotExistException;
import com.movietickets.ticketbookingservice.exceptions.UserDoesNotExistException;
import com.movietickets.ticketbookingservice.models.*;
import com.movietickets.ticketbookingservice.repositories.MovieBookingRepository;
import com.movietickets.ticketbookingservice.repositories.MovieRepository;
import com.movietickets.ticketbookingservice.repositories.NowShowingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class MovieBookingService {
    @Autowired
    private NowShowingRepository nowShowingRepository;

    @Value("${serviceUrl}")
    private String serviceUrl;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private MovieBookingRepository movieBookingRepository;

    @Autowired
    private MovieRepository movieRepository;

    public MovieBooking bookTickets(MovieBooking movieBooking) {
        NowShowingId nowShowingId=new NowShowingId(movieBooking.getMovieId(), movieBooking.getLocation(), movieBooking.getShowTime());
        NowShowing nowShowing=nowShowingRepository.findById(nowShowingId).orElse(null);
        MovieBookingId movieBookingId =new MovieBookingId(movieBooking.getUserName(), movieBooking.getMovieId());
        Movie movie= movieRepository.findById(movieBooking.getMovieId()).orElse(null);
        MovieBooking movieBookingCheck = movieBookingRepository.findById(movieBookingId).orElse(null);
        if(getUsername(movieBooking.getUserName())!=HttpStatus.OK){
            throw new UserDoesNotExistException("User "+ movieBooking.getUserName()+" does not exist.");
        }
        else if (movie==null){
            throw new MovieDoesNotExistException("Movie does not exist.");
        }
        else if(nowShowing==null){
            throw new NowShowingDoesNotExistException("Movie not showing at this location and time.");
        }
        else if(movieBookingCheck ==null){
            return movieBookingRepository.save(movieBooking);
        }
        else{
            throw new BookingExistsException("Tickets already booked by "+ movieBooking.getUserName()+" for movie "
                    +movie.getMovieName()+" at "+ movieBookingCheck.getLocation()
                    +" and "+ movieBooking.getShowTime()+".");
        }
    }

    private HttpStatusCode getUsername(String userName) {
        try {
            ResponseEntity<String> response = restTemplate.exchange(serviceUrl + "getUser?userName=" + userName,
                    HttpMethod.GET, null, String.class);
            return response.getStatusCode();
        }
        catch (Exception e){
            return HttpStatus.NOT_FOUND;
        }

    }

    public void cancelTickets(String userName, Long movieId) {
        MovieBookingId movieBookingId =new MovieBookingId(userName,movieId);
        MovieBooking movieBooking = movieBookingRepository.findById(movieBookingId).orElse(null);
        if(movieBooking ==null){
            throw new NowShowingDoesNotExistException("No tickets found.");
        }
        else{
            movieBookingRepository.delete(movieBooking);
        }
    }

    public List<MovieBooking> getAllBookings(){
        if(!movieBookingRepository.findAll().isEmpty()){
            return movieBookingRepository.findAll();
        }
        else {
            throw new NowShowingDoesNotExistException("No bookings found.");
        }
    }
}
