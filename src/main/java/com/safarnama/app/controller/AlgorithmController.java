package com.safarnama.app.controller;

import com.safarnama.app.model.Hotel;
import com.safarnama.app.service.HotelService;
import com.safarnama.app.service.algo.AlgorithmTimer;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/algorithms")
@RequiredArgsConstructor
public class AlgorithmController {

    private final HotelService hotelService;

    @GetMapping("/compare")
    public Map<String, Long> compareSorting() {
        List<Hotel> sample = hotelService.byCity("Lahore");
        Map<String, Long> res = new HashMap<>();
        res.put("bubbleNs",  AlgorithmTimer.timeBubble(sample, Comparator.comparingDouble(Hotel::getPricePerNight)));
        res.put("mergeNs",   AlgorithmTimer.timeMerge(sample, Comparator.comparingDouble(Hotel::getPricePerNight)));
        res.put("quickNs",   AlgorithmTimer.timeQuick(sample, Comparator.comparingDouble(Hotel::getPricePerNight)));
        return res;
    }
}