package com.bogdanov.restaurantfinder.repository;

import com.bogdanov.restaurantfinder.exception.RestaurantNotFoundException;
import com.bogdanov.restaurantfinder.model.Restaurant;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.util.Collection;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Optional;
import java.util.UUID;

@Repository
public class JsonRestaurantRepository implements RestaurantRepository {

    private final Map<UUID, Restaurant> byId;
    private final NavigableMap<Double, Restaurant> byX;

    public JsonRestaurantRepository(RestaurantJsonLoader loader) throws IOException {
        final var index = new RestaurantIndex(loader.load());

        this.byId = index.byId();
        this.byX = index.byX();
    }

    @Override
    public Collection<Restaurant> findAll(double fromX, double toX) {
        return byX.subMap(fromX, true, toX, true).values();
    }

    @Override
    public Optional<Restaurant> findById(UUID id) {
        return Optional.ofNullable(byId.get(id));
    }

    @Override
    public Restaurant getById(UUID id) {
        return findById(id)
                .orElseThrow(() -> new RestaurantNotFoundException(id));
    }
}
