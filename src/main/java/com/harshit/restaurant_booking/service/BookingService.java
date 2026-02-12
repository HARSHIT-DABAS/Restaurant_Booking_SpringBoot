package com.harshit.restaurant_booking.service;

import com.harshit.restaurant_booking.dto.BookingRequest;
import com.harshit.restaurant_booking.entity.*;
import com.harshit.restaurant_booking.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final RestaurantRepository restaurantRepository;
    private final RestaurantTableRepository tableRepository;
    private final UserRepository userRepository;

    public String createBooking(BookingRequest request) {

        // Get logged-in user email from SecurityContext
        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Restaurant restaurant = restaurantRepository.findById(request.getRestaurantId())
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        // Get all tables of restaurant
        List<RestaurantTable> tables =
                tableRepository.findByRestaurantId(restaurant.getId());

        // Filter tables by capacity
        for (RestaurantTable table : tables) {

            if (table.getCapacity() >= request.getNumberOfGuests()) {

                boolean alreadyBooked = bookingRepository
                        .findByTableAndBookingDateAndBookingTime(
                                table,
                                request.getBookingDate(),
                                request.getBookingTime()
                        ).isPresent();

                if (!alreadyBooked) {

                    Booking booking = Booking.builder()
                            .bookingDate(request.getBookingDate())
                            .bookingTime(request.getBookingTime())
                            .numberOfGuests(request.getNumberOfGuests())
                            .user(user)
                            .table(table)
                            .status("CONFIRMED")
                            .build();

                    bookingRepository.save(booking);

                    return "Booking confirmed! Table assigned: "
                            + table.getTableNumber();
                }
            }
        }

        throw new RuntimeException("No tables available for selected slot.");
    }
}
