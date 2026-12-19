package com.example.hotelManagement.services;

import lombok.Data;

@Data
public class FinalResponse {

    private double finalAmount;
    private Long daysCount;
    private BookingDetails.RoomType roomType;
    private double pricePerday;

}
