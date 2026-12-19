package com.example.hotelManagement.services;

import com.example.hotelManagement.entity.GuestEntity;
import com.example.hotelManagement.entity.RoomEntity;
import com.example.hotelManagement.exceptions.GuestNotFoundException;
import com.example.hotelManagement.repository.GuestRepository;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.HashSet;

@Transactional
@Service
public class GuestManagement {

    private final GuestRepository guestRepository;

    public GuestManagement(GuestRepository guestRepository) {
        this.guestRepository = guestRepository;
    }

    public String registerGuest(GuestEntity guestEntity)
    {
        guestRepository.save(guestEntity);
        return "Guest Registered Successfully";

    }
    public GuestEntity searchGuest(Long guestId)
    {

        return guestRepository.findById(guestId).orElseThrow(()->new GuestNotFoundException("Guest Not found: "+guestId));


    }

    public HashMap<String ,GuestEntity>updateGuest(Long guestId,GuestEntity guestEntity)
    {
        searchGuest(guestId);
        guestEntity.setGuestId(guestId);
        guestRepository.save(guestEntity);
        GuestEntity guestEntity1=  searchGuest(guestId);
        HashMap<String,GuestEntity> response=new HashMap<>();
        response.put("Updated Info:\n",guestEntity1);
        return response;


    }

    public String viewGuestHistory(Long guestId) {
        return null;
    }

    public HashMap<String ,GuestEntity> bookRoom(Long guestId, RoomEntity roomEntity)
    {

    }
}
