package com.example.travelbooking.controller;

import com.example.travelbooking.entity.Booking;
import com.example.travelbooking.entity.Flight;
import com.example.travelbooking.entity.Traveler;
import com.example.travelbooking.repository.FlightRepository;
import com.example.travelbooking.repository.TravelerRepository;
import com.example.travelbooking.service.BookingService;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TravelController {

    private final TravelerRepository travelerRepository;
    private final FlightRepository flightRepository;
    private final BookingService bookingService;

    public TravelController(TravelerRepository travelerRepository,
                            FlightRepository flightRepository,
                            BookingService bookingService) {
        this.travelerRepository = travelerRepository;
        this.flightRepository = flightRepository;
        this.bookingService = bookingService;
    }

   
    @GetMapping("/flights")
    public List<Flight> getFlights() {
        return flightRepository.findAll();
    }
	
	@PostMapping("/flights")
	public Flight createFlight(@RequestBody Flight flight) {
		return flightRepository.save(flight);
	}

    @PostMapping("/travelers")
    public Traveler createTraveler(@RequestBody Traveler traveler) {
        return travelerRepository.save(traveler);
    }

    @PostMapping("/bookings")
    public Booking bookFlight(@RequestParam Long travelerId, @RequestParam Long flightId) {
        Traveler traveler = travelerRepository.findById(travelerId).orElseThrow();
        Flight flight = flightRepository.findById(flightId).orElseThrow();
        return bookingService.createBooking(traveler, flight);
    }

    @GetMapping("/travelers/{id}/bookings")
	public Page<Booking> getBookings(
			@PathVariable Long id,
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "5") int size
	) {
		return bookingService.getTravelerBookings(id, PageRequest.of(page, size));
	}
	
	@PostMapping("/external")
	public String callExternal() {
		return bookingService.callExternalApi();
	}
}
