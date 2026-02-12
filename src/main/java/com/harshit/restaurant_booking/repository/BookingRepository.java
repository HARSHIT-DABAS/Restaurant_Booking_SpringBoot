package com.harshit.restaurant_booking.repository;

import com.harshit.restaurant_booking.entity.Booking;
import com.harshit.restaurant_booking.entity.RestaurantTable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    Optional<Booking> findByTableAndBookingDateAndBookingTime(
            RestaurantTable table,
            LocalDate bookingDate,
            LocalTime bookingTime
    );
}
