package com.safarnama.app.service;

import com.safarnama.app.model.Destination;
import com.safarnama.app.repository.DestinationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DestinationService {

    private final DestinationRepository repository;

    public List<Destination> getAll() { return repository.findAll(); }

    public Destination save(Destination d) { return repository.save(d); }

    public List<Destination> searchByName(String name) {
        // Linear search DSA demo
        List<Destination> all = repository.findAll();
        return all.stream()
                  .filter(d -> d.getName().toLowerCase().contains(name.toLowerCase()))
                  .toList();
    }
}