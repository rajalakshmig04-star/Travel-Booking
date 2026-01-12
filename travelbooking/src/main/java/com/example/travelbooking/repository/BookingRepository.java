package com.example.travelbooking.repository;

import com.example.travelbooking.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    @Query("""
           SELECT b
           FROM Booking b
           JOIN b.traveler t
           WHERE t.id = :travelerId
           """)
    Page<Booking> findBookingsByTravelerId(
            @Param("travelerId") Long travelerId,
            Pageable pageable
    );
}
