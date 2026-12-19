package com.example.hotelManagement.repository;

import com.example.hotelManagement.entity.GuestEntity;
import com.example.hotelManagement.entity.RoomEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuestRepository  extends JpaRepository<GuestEntity,Long> {

}
