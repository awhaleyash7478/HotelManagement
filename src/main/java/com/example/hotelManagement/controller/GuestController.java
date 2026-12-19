package com.example.hotelManagement.controller;

import com.example.hotelManagement.entity.GuestEntity;
import com.example.hotelManagement.services.GuestManagement;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.HashSet;

@RestController
@RequestMapping("/guest")
public class GuestController {
    GuestManagement guestManagement;
    public GuestController(GuestManagement guestManagement)
    {
        this.guestManagement=guestManagement;
    }
    @PostMapping
    public String registerGuest(@RequestBody @Valid GuestEntity guestEntity)
    {
        return guestManagement.registerGuest(guestEntity);
    }
    @PutMapping("/update/{guestId}")
    public HashMap<String,GuestEntity>updateGuest(@Valid @PathVariable Long guestId,@RequestBody GuestEntity guestEntity)
    {
        return guestManagement.updateGuest(guestId,guestEntity);

    }
    @GetMapping("/{guestId}")
    public GuestEntity searchGuest(@PathVariable Long guestId)
    {
        return guestManagement.searchGuest(guestId);
    }
    @GetMapping("/history/{guestid}")
    public String viewGuestHistory(@PathVariable Long guestid)
    {
        return guestManagement.viewGuestHistory(guestid);
    }
}
