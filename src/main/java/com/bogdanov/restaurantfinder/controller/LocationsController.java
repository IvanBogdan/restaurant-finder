package com.bogdanov.restaurantfinder.controller;

import com.bogdanov.restaurantfinder.dto.RestaurantDetailsDto;
import com.bogdanov.restaurantfinder.dto.SearchLocationsResponse;
import com.bogdanov.restaurantfinder.dto.SearchRequest;
import com.bogdanov.restaurantfinder.model.Coordinate;
import com.bogdanov.restaurantfinder.service.RestaurantService;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@Validated
public class LocationsController {

    private final RestaurantService restaurantService;

    public LocationsController(RestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }

    @GetMapping("/location/{id}")
    public RestaurantDetailsDto get(@PathVariable UUID id) {
        return restaurantService.getById(id);
    }

    @GetMapping("/search_locations")
    public SearchLocationsResponse search(@Valid SearchRequest request) {
        final var userCoordinate = new Coordinate(request.x(), request.y());
        return new SearchLocationsResponse(
                userCoordinate,
                restaurantService.search(userCoordinate));
    }
}
