package com.movietickets.ticketbookingservice.exceptions;

public class MovieExistsException extends RuntimeException{
    public MovieExistsException(String s){
        super(s);
    }
}
