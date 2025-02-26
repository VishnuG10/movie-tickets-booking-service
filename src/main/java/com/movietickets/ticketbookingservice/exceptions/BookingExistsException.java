package com.movietickets.ticketbookingservice.exceptions;

public class BookingExistsException extends RuntimeException {
    public BookingExistsException(String s) {
        super(s);
    }
}
