package com.movietickets.ticketbookingservice.exceptions;

public class MovieDoesNotExistException extends RuntimeException{
    public MovieDoesNotExistException(String message){
        super(message);
    }
}
