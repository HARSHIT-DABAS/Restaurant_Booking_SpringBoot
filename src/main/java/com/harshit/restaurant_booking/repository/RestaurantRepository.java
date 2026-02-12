package com.harshit.restaurant_booking.repository;

import com.harshit.restaurant_booking.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {
}
