package com.bogdanov.restaurantfinder.dto;

import com.bogdanov.restaurantfinder.model.Coordinate;

import java.util.List;

public record SearchLocationsResponse(
        Coordinate userLocation,
        List<RestaurantSearchDto> locations) {
}
