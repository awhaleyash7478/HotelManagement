package com.example.hotelManagement.exceptions;

public class RoomNotFoundException extends  RuntimeException{
    public RoomNotFoundException(String msg)
    {
        super(msg);
    }
}
