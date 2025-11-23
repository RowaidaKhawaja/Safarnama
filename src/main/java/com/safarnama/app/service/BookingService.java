package com.safarnama.app.service;

import com.safarnama.app.model.*;
import com.safarnama.app.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final FlightRepository flightRepository;
    private final HotelRepository hotelRepository;

    @Transactional
    public Booking create(Long userId, Long flightId, Long hotelId,
                          LocalDate checkIn, LocalDate checkOut) {

        Flight flight = flightRepository.findById(flightId).orElseThrow();  // ✔ lower-case
        Hotel hotel   = hotelRepository.findById(hotelId).orElseThrow();    // ✔

        if (flight.getSeatsAvailable() <= 0) throw new RuntimeException("No seats");

        Booking b = Booking.builder()
                .user(User.builder().id(userId).build())
                .flight(flight)
                .hotel(hotel)
                .checkIn(checkIn)
                .checkOut(checkOut)
                .status(Booking.Status.CONFIRMED)
                .totalPrice(flight.getPrice() +
                            hotel.getPricePerNight() * (checkOut.toEpochDay() - checkIn.toEpochDay()))
                .build();

        flight.setSeatsAvailable(flight.getSeatsAvailable() - 1);
        flightRepository.save(flight);

        return bookingRepository.save(b);
    }

    public List<Booking> byUser(Long userId) {
        return bookingRepository.findAll().stream()
                .filter(book -> book.getUser().getId().equals(userId))
                .toList();
    }

    @Transactional
    public void cancel(Long bookingId) {
        Booking b = bookingRepository.findById(bookingId).orElseThrow();
        b.setStatus(Booking.Status.CANCELLED);
        Flight f = b.getFlight();
        f.setSeatsAvailable(f.getSeatsAvailable() + 1);
        flightRepository.save(f);
        bookingRepository.save(b);
    }
}