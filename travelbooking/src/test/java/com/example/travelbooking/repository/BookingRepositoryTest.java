package com.example.travelbooking.repository;

import com.example.travelbooking.entity.Booking;
import com.example.travelbooking.entity.Flight;
import com.example.travelbooking.entity.Traveler;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class BookingRepositoryTest {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private TravelerRepository travelerRepository;

    @Autowired
    private FlightRepository flightRepository;

    @Test
    void shouldReturnBookingsWithPagination() {

        // Arrange (Given)
        Traveler traveler = travelerRepository.save(
                new Traveler("hari", "hari@test.com")
        );

        Flight flight = flightRepository.save(
                new Flight("AI101", "Delhi", "Mumbai")
        );

        bookingRepository.save(new Booking(traveler, flight));
        bookingRepository.save(new Booking(traveler, flight));

        // Act (When)
        Page<Booking> page = bookingRepository.findBookingsByTravelerId(
                traveler.getId(),
                PageRequest.of(0, 1)
        );

        // Assert (Then)
        assertThat(page.getTotalElements()).isEqualTo(2);
        assertThat(page.getContent().size()).isEqualTo(1);
        assertThat(page.getContent().get(0).getTraveler().getName())
                .isEqualTo("Alice");
    }
}
