package com.example.hotelManagement.services;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class BookingDetails {


@FutureOrPresent
LocalDate chechInDate;
@FutureOrPresent
LocalDate checkOutDate;

@Positive
Long guestCount;
    public enum RoomType {
        SINGLE,
        DOUBLE,
        DELUXE,
        SUITE
    }
@Enumerated(EnumType.STRING)
private RoomType roomType;
@Positive

Long daysCount;





}
