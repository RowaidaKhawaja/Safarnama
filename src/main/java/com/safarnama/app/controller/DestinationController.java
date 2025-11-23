package com.safarnama.app.controller;

import com.safarnama.app.model.Destination;
import com.safarnama.app.service.DestinationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/destinations")
@RequiredArgsConstructor
public class DestinationController {

    private final DestinationService service;

    @GetMapping
    public List<Destination> all() { return service.getAll(); }

    @GetMapping("/search")
    public List<Destination> search(@RequestParam String name) {
        return service.searchByName(name);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Destination create(@RequestBody Destination d) { return service.save(d); }
}