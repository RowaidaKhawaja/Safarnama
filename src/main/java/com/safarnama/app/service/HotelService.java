package com.safarnama.app.service;

import com.safarnama.app.model.Hotel;
import com.safarnama.app.repository.HotelRepository;   // ✔ confirm this import
import com.safarnama.app.service.algo.SortingAlgorithms;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HotelService {

    private final HotelRepository repository;   // ✔ was probably UserRepository before

    public List<Hotel> byCity(String city) {
        return repository.findAll().stream()
                .filter(h -> h.getCity().equalsIgnoreCase(city))
                .toList();
    }

    public List<Hotel> sortByPriceBubble(List<Hotel> list) {
        List<Hotel> copy = new ArrayList<>(list);
        SortingAlgorithms.bubbleSort(copy, Comparator.comparingDouble(Hotel::getPricePerNight));
        return copy;
    }

    public List<Hotel> sortByRatingMerge(List<Hotel> list) {
        List<Hotel> copy = new ArrayList<>(list);
        SortingAlgorithms.mergeSort(copy, Comparator.comparingDouble(Hotel::getRating).reversed());
        return copy;
    }
}