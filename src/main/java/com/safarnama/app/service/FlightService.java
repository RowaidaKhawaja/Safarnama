package com.safarnama.app.service;

import com.safarnama.app.model.Flight;
import com.safarnama.app.repository.FlightRepository;
import com.safarnama.app.service.algo.SortingAlgorithms;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FlightService {

    private final FlightRepository repository;

    public List<Flight> search(String src, String dest) {
        return repository.findAll().stream()
                .filter(f -> f.getSource().equalsIgnoreCase(src)
                          && f.getDestination().equalsIgnoreCase(dest))
                .toList();
    }

    public List<Flight> sortByPriceMerge(List<Flight> input) {
        List<Flight> copy = new ArrayList<>(input);
        SortingAlgorithms.mergeSort(copy, Comparator.comparingDouble(Flight::getPrice));
        return copy;
    }

    public List<Flight> sortByPriceQuick(List<Flight> input) {
        List<Flight> copy = new ArrayList<>(input);
        SortingAlgorithms.quickSort(copy, Comparator.comparingDouble(Flight::getPrice));
        return copy;
    }
}