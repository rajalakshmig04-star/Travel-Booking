package com.example.travelbooking.service;

import com.example.travelbooking.entity.Booking;
import com.example.travelbooking.entity.Flight;
import com.example.travelbooking.entity.Traveler;
import com.example.travelbooking.repository.BookingRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class BookingService {
	
	@Autowired
	private RestTemplate restTemplate;


    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public Booking createBooking(Traveler traveler, Flight flight) {
        return bookingRepository.save(new Booking(traveler, flight));
    }

    public Page<Booking> getTravelerBookings(Long travelerId, Pageable pageable) {
        return bookingRepository.findBookingsByTravelerId(travelerId, pageable);
    }
	
	public String callExternalApi() {
	return restTemplate.getForObject("https://www.google.com", String.class);
	}

}
