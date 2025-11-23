package com.safarnama.app.controller;

import com.safarnama.app.model.Hotel;
import com.safarnama.app.service.HotelService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hotels")
@RequiredArgsConstructor
public class HotelController {

    private final HotelService service;

    @GetMapping
    public List<Hotel> byCity(@RequestParam String city) {
        return service.byCity(city);
    }

    @GetMapping("/sort/bubble")
    public List<Hotel> sortBubble(@RequestParam String city) {
        return service.sortByPriceBubble(service.byCity(city));
    }

    @GetMapping("/sort/merge")
    public List<Hotel> sortMerge(@RequestParam String city) {
        return service.sortByRatingMerge(service.byCity(city));
    }
}