package com.example.hotelManagement.controller;

import com.example.hotelManagement.entity.RoomEntity;
import com.example.hotelManagement.exceptions.RoomNotFoundException;
import com.example.hotelManagement.services.RoomManagement;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hotel")
public class HotelController {
    public HotelController(RoomManagement roomManagement)
    {
        this.roomManagement=roomManagement;
    }
    RoomManagement roomManagement;
    @PostMapping
    public String addRoom(@RequestBody RoomEntity roomEntity)
    {
        return roomManagement.addRoom(roomEntity);
    }
    @DeleteMapping("/delete/{roomNo}")
    public String deleleRoomByNo(@PathVariable  Long roomNo)throws RoomNotFoundException
    {
        return roomManagement.deleteRoomByNo(roomNo);
    }
    @GetMapping
    public List<RoomEntity> viewAllRooms()
    {
        return roomManagement.viewAllRooms();

    }
    @GetMapping("/search/{roomNo}")
    public RoomEntity searchRoom(@PathVariable  Long roomNo)throws RoomNotFoundException
    {
        return roomManagement.searchByRoomNo(roomNo);

    }
    @PutMapping("/update/{roomNo}")
    public String updateRoom(@PathVariable Long roomNo,@RequestBody RoomEntity roomEntity) throws RoomNotFoundException
    {
      return    roomManagement.updateRoomByRoomNo(roomNo,roomEntity);

    }
    @GetMapping("/price/{price}")
    public List<RoomEntity> filterRoomByPrice(@PathVariable Double price)throws RoomNotFoundException
    {
        return roomManagement.filterRoomByPrice(price);
    }
    @GetMapping("/capacity/{cap}")
    public List<RoomEntity>filterRoomByCap(@PathVariable Long cap)throws RoomNotFoundException
    {
        return roomManagement.filterRoomByCap(cap);
    }
}
