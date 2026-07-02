package com.bogdanov.restaurantfinder.dto;

import com.bogdanov.restaurantfinder.model.Coordinate;

import java.net.URI;
import java.util.UUID;

public record RestaurantDetailsDto(
        UUID id,
        String name,
        String type,
        String openningHours,
        URI image,
        Coordinate coordinate) {
}
