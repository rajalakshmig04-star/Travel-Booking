package com.example.travelbooking.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    private Traveler traveler;

    @ManyToOne
    private Flight flight;

    public Booking() {}
    public Booking(Traveler traveler, Flight flight) {
        this.traveler = traveler;
        this.flight = flight;
    }

}
