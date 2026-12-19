package com.example.hotelManagement.services;

import com.example.hotelManagement.entity.RoomEntity;
import com.example.hotelManagement.repository.HotelRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Service
public class BookingManagement {
BookingDetails bookingDetails;
    HotelRepository hotelRepository;


    public BookingManagement(HotelRepository hotelRepository,BookingDetails bookingDetails) {
        this.bookingDetails=bookingDetails;
        this.hotelRepository = hotelRepository;
    }


    public Object getBookingDetails(BookingDetails bookingDetails) {
        Long guestCount = bookingDetails.getGuestCount();
        String roomType = bookingDetails.getRoomType().toString();


        Object o = checkRoomAvailability(guestCount, roomType);
        return o;


    }

    public Object checkRoomAvailability(Long guestCount, String roomType) {
        List<RoomEntity> roomEntities = hotelRepository.findAllByMaxCapGreaterThanEqualAndRoomTypeAndRoomStatus(guestCount, roomType, "AVAILABLE");
        if (roomEntities.isEmpty()) {
            return "No rooms available";
        } else {
            return roomEntities;
        }


    }

    public Object bookRoom(Long roomNum) {
        RoomEntity roomEntity = hotelRepository.findByRoomNumberAndRoomStatus(roomNum, "AVAILABLE");
        if (roomEntity != null) {
            double price=roomEntity.getPrice();
            Long noOfDays=bookingDetails.getDaysCount();
            double finalAmount=price*noOfDays;
            FinalResponse finalResponse=new FinalResponse();
            finalResponse.setDaysCount(noOfDays);
            finalResponse.setFinalAmount(finalAmount);
            finalResponse.setPricePerday(price);
            finalResponse.setRoomType(bookingDetails.getRoomType());
            return "room booked succesfully"+finalResponse;
        } else {
            return "Room not available";
        }


    }
}
