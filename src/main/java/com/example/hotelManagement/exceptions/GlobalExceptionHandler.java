package com.example.hotelManagement.exceptions;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(RoomNotFoundException.class)
    public String  handleRoomNotFoundException(RoomNotFoundException roomNotFoundException)
    {

        return roomNotFoundException.getMessage();
    }
}
