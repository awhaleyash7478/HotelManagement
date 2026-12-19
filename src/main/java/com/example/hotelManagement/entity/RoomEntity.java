package com.example.hotelManagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Entity
@Data
public class RoomEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long roomID;
   @NotNull(message = "room number can't be empty")
    private Long roomNumber;
    @NotBlank
    private String roomType;
  @NotNull
    @Positive
    private Double price;
    @NotNull
    @Positive
    private Long maxCap;
    @NotNull
    @PositiveOrZero
    private Long floorNo;
    public enum RoomStatus {
        AVAILABLE,
        OCCUPIED,
        MAINTENANCE
    }
    @Enumerated(EnumType.STRING)
    private RoomStatus roomStatus;


}
