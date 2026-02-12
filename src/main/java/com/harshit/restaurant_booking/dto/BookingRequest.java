package com.harshit.restaurant_booking.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class BookingRequest {

    private Long restaurantId;
    private LocalDate bookingDate;
    private LocalTime bookingTime;
    private int numberOfGuests;
}
