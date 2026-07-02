package com.bogdanov.restaurantfinder.repository;

import com.bogdanov.restaurantfinder.model.Restaurant;

import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import java.util.UUID;

import static java.util.function.Function.identity;
import static java.util.stream.Collectors.toMap;

public class RestaurantIndex {

    private final Map<UUID, Restaurant> byId;
    private final NavigableMap<Double, Restaurant> byX;

    public RestaurantIndex(List<Restaurant> restaurants) {

        this.byId = restaurants.stream()
                .collect(toMap(Restaurant::id, identity()));

        this.byX = restaurants.stream()
                .collect(toMap(
                        r -> r.coordinate().x(),
                        identity(),
                        (existing, ignored) -> existing,
                        TreeMap::new));
    }

    public Map<UUID, Restaurant> byId() {
        return byId;
    }

    public NavigableMap<Double, Restaurant> byX() {
        return byX;
    }
}
