package com.safarnama.app.controller;

import com.safarnama.app.model.Flight;
import com.safarnama.app.service.FlightService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flights")
@RequiredArgsConstructor
public class FlightController {

    private final FlightService service;

    @GetMapping("/search")
    public List<Flight> search(@RequestParam String source,
                               @RequestParam String destination) {
        return service.search(source, destination);
    }

    @GetMapping("/sort/merge")
    public List<Flight> sortMerge(@RequestParam String source,
                                  @RequestParam String destination) {
        List<Flight> found = service.search(source, destination);
        return service.sortByPriceMerge(found);
    }

    @GetMapping("/sort/quick")
    public List<Flight> sortQuick(@RequestParam String source,
                                  @RequestParam String destination) {
        List<Flight> found = service.search(source, destination);
        return service.sortByPriceQuick(found);
    }
}