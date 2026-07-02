package com.bogdanov.restaurantfinder.repository;

import com.bogdanov.restaurantfinder.model.Restaurant;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface RestaurantRepository {

    Collection<Restaurant> findAll(double fromX, double toX);

    Optional<Restaurant> findById(UUID id);

    Restaurant getById(UUID id);
}
