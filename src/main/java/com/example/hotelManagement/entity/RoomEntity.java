package com.example.hotelManagement.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class RoomEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long roomID;
    private Long roomNumber;
    private String roomType;
    private Double price;
    private Long maxCap;
    private Long floorNo;
    private String roomStatus;


}
