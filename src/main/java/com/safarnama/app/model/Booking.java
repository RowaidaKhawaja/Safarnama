package com.safarnama.app.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User user;

    @ManyToOne
    private Flight flight;

    @ManyToOne
    private Hotel hotel;

    private LocalDate checkIn;
    private LocalDate checkOut;

    private Double totalPrice;

    @Enumerated(EnumType.STRING)
    private Status status;

    public enum Status { CONFIRMED, CANCELLED }
}