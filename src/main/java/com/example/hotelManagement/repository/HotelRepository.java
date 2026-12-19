package com.example.hotelManagement.repository;

import com.example.hotelManagement.entity.RoomEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface HotelRepository extends JpaRepository<RoomEntity,Long> {
    void deleteByRoomNumber(Long roomNumber);

    RoomEntity searchByRoomNumber(Long roomNo);

    List<RoomEntity> searchAllByPrice(Double price);

    List<RoomEntity> searchAllByMaxCap(Long capacity);

    List<RoomEntity> findAllByMaxCapGreaterThanEqualAndRoomTypeAndRoomStatus(Long guestCount,String roomType,String status );

    RoomEntity findByRoomNumberAndRoomStatus(Long roomNum,String status);

}
