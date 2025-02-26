package com.movietickets.ticketbookingservice.exceptions;

public class NowShowingDoesNotExistException extends RuntimeException{
    public NowShowingDoesNotExistException(String message){
        super(message);
    }
}
