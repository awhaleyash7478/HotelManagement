package com.example.hotelManagement.controller;

import com.example.hotelManagement.services.BookingDetails;
import com.example.hotelManagement.services.BookingManagement;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/booking")
public class BookingController {

    BookingManagement bookingManagement;
    public BookingController(BookingManagement bookingManagement)

    {
        this.bookingManagement=bookingManagement;
    }
    @GetMapping
    public Object getBookingDetails(@RequestBody @Valid BookingDetails bookingDetails)
    {
        return  bookingManagement.getBookingDetails(bookingDetails);

    }
    @PostMapping("/book/{roomNo}")
    public String selectRoom(@PathVariable Long roomNo)
    {


    }
}
