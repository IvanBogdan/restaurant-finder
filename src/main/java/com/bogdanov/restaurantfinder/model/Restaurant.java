package com.bogdanov.restaurantfinder.model;

import com.bogdanov.restaurantfinder.exception.RestaurantCoordinateException;

import java.net.URI;
import java.util.UUID;

public record Restaurant(
        UUID id,
        String name,
        String type,
        String openningHours,
        URI image,
        Coordinate coordinate) {

    public Restaurant {
        if (coordinate.x() != coordinate.y()) {
            throw new RestaurantCoordinateException("Expected coordinate with x=y");
        }
    }
}
