package com.safarnama.app.controller;

import com.safarnama.app.model.Booking;
import com.safarnama.app.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService service;

    @PostMapping
    public Booking create(@AuthenticationPrincipal UserDetails user,
                          @RequestParam Long flightId,
                          @RequestParam Long hotelId,
                          @RequestParam LocalDate checkIn,
                          @RequestParam LocalDate checkOut) {
        Long userId = getUserId(user);
        return service.create(userId, flightId, hotelId, checkIn, checkOut);
    }

    @GetMapping("/user")
    public List<Booking> my(@AuthenticationPrincipal UserDetails user) {
        return service.byUser(getUserId(user));
    }

    @DeleteMapping("/{id}")
    public void cancel(@PathVariable Long id) {
        service.cancel(id);
    }

    private Long getUserId(UserDetails u) {
        // email == username
        return ((com.safarnama.app.model.User) u).getId();
    }
}