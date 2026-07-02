package com.bogdanov.restaurantfinder.repository;

import com.bogdanov.restaurantfinder.model.Restaurant;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Component
public class RestaurantJsonLoader {

    private final ObjectMapper mapper;

    public RestaurantJsonLoader(ObjectMapper mapper) {
        this.mapper = mapper;
    }

    public List<Restaurant> load() throws IOException {
        final var resolver = new PathMatchingResourcePatternResolver();
        final var resources = resolver.getResources("classpath:restaurants/*.json");

        List<Restaurant> result = new ArrayList<>();
        for (final var r : resources) {
            try (final var is = r.getInputStream()) {
                result.add(mapper.readValue(is, Restaurant.class));
            }
        }

        return result;
    }
}
