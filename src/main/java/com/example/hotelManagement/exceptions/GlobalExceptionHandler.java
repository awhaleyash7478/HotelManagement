package com.example.hotelManagement.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(RoomNotFoundException.class)
    public String  handleRoomNotFoundException(RoomNotFoundException roomNotFoundException)
    {

        return roomNotFoundException.getMessage();
    }
    @ExceptionHandler(GuestNotFoundException.class)
    public ResponseEntity<String> handleGuestNotFoundException(GuestNotFoundException guestNotFoundException)
    {
        return new ResponseEntity<>(guestNotFoundException.getMessage(), HttpStatus.NOT_FOUND);
    }
}
