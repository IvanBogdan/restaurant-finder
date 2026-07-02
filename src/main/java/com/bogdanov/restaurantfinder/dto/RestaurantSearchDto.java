package com.bogdanov.restaurantfinder.dto;

import com.bogdanov.restaurantfinder.model.Coordinate;

import java.util.UUID;

public record RestaurantSearchDto(
        UUID id,
        String name,
        Coordinate coordinate,
        double distance) {
}
