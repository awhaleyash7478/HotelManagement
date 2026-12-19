package com.example.hotelManagement.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Data
public class GuestEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
private Long guestId;
    @NotBlank
private String fullName;
    @Email
private String email;
    @NotBlank
    private String mobNo;
}
