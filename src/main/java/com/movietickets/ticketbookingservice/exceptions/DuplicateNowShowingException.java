package com.movietickets.ticketbookingservice.exceptions;

public class DuplicateNowShowingException extends RuntimeException {
    public DuplicateNowShowingException(String message) {
        super(message);
    }
}
