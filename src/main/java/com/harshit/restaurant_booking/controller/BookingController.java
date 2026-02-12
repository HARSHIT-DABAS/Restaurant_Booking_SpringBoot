package com.harshit.restaurant_booking.controller;

import com.harshit.restaurant_booking.dto.BookingRequest;
import com.harshit.restaurant_booking.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public String bookTable(@RequestBody BookingRequest request) {
        return bookingService.createBooking(request);
    }
}
