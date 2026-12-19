package com.example.hotelManagement.services;

import com.example.hotelManagement.entity.RoomEntity;
import com.example.hotelManagement.exceptions.RoomNotFoundException;
import com.example.hotelManagement.repository.HotelRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class RoomManagement {

     HotelRepository hotelRepository;

    public RoomManagement(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    public String addRoom(RoomEntity roomEntity)
    {
        RoomEntity roomNumber=hotelRepository.searchByRoomNumber(roomEntity.getRoomNumber());
        if(roomNumber!=null)
        {
            return "room already exists";
        }


        hotelRepository.save(roomEntity);
        return "Room added Successfully";


    }
    public String deleteRoomByNo(Long roomNo)
    {
       searchByRoomNo(roomNo);
       hotelRepository.deleteByRoomNumber(roomNo);
       return "Room deleted Successfully";


    }

    public List<RoomEntity> viewAllRooms()
    {
        return hotelRepository.findAll();

    }
    public RoomEntity searchByRoomNo(Long roomNo)
    {

        RoomEntity roomEntity= hotelRepository.searchByRoomNumber(roomNo);
        if(roomEntity==null)
        {
            throw new RoomNotFoundException("Room Not Found");
        }else
        {
            return roomEntity;
        }
    }

    public String updateRoomByRoomNo(Long roomNo,RoomEntity roomEntity)
    {
     RoomEntity roomEntity1=  searchByRoomNo(roomNo);
       roomEntity.setRoomID(roomEntity1.getRoomID());
       hotelRepository.save(roomEntity);
       return "Room updated successfully";

    }

    public List<RoomEntity> filterRoomByPrice(Double price)   {
       List<RoomEntity> roomEntities=    hotelRepository.searchAllByPrice(price);
        if(roomEntities.isEmpty())
        {
            throw  new RoomNotFoundException("room not found");
        }else
        {
            return roomEntities;
        }
    }

    public List<RoomEntity> filterRoomByCap(Long capacity)
    {

        List<RoomEntity> roomEntities=    hotelRepository.searchAllByMaxCap(capacity);
        if(roomEntities.isEmpty())
        {
            throw  new RoomNotFoundException("room not found");
        }else
        {
            return roomEntities;
        }
    }

}
