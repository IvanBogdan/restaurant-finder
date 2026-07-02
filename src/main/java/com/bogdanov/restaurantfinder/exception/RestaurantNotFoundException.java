package com.bogdanov.restaurantfinder.exception;

import java.util.UUID;

public class RestaurantNotFoundException extends RuntimeException {
    public RestaurantNotFoundException(UUID id) {
        super("Restaurant is not found: %s".formatted(id));
    }
}
