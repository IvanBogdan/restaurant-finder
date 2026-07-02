package com.bogdanov.restaurantfinder.service;

import com.bogdanov.restaurantfinder.dto.RestaurantDetailsDto;
import com.bogdanov.restaurantfinder.dto.RestaurantSearchDto;
import com.bogdanov.restaurantfinder.model.Coordinate;
import com.bogdanov.restaurantfinder.model.Restaurant;
import com.bogdanov.restaurantfinder.repository.RestaurantRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static java.lang.Math.hypot;
import static java.lang.Math.sqrt;
import static java.util.Comparator.comparingDouble;
import static java.util.Optional.empty;

@Service
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;

    public RestaurantService(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    public List<RestaurantSearchDto> search(Coordinate userCoordinate) {
        return findXRange(userCoordinate).stream()
                .flatMap(range -> restaurantRepository.findAll(range.from(), range.to()).stream())
                .map(restaurant -> toDto(restaurant, distance(restaurant.coordinate(), userCoordinate)))
                .sorted(comparingDouble(RestaurantSearchDto::distance))
                .toList();
    }

    public RestaurantDetailsDto getById(UUID id) {
        return toDto(restaurantRepository.getById(id));
    }

    private static Optional<Range> findXRange(Coordinate userCoordinate) {
        double px = userCoordinate.x();
        double py = userCoordinate.y();

        double s = px + py;
        double c = px * px + py * py;

        double discriminant = s * s - c;
        if (discriminant < 0) {
            return empty();
        }

        double delta = sqrt(discriminant);
        return Optional.of(new Range(s - delta, s + delta));
    }

    private static double distance(Coordinate from, Coordinate to) {
        return hypot(from.x() - to.x(), from.y() - to.y());
    }

    private static RestaurantSearchDto toDto(Restaurant restaurant, double distance) {
        return new RestaurantSearchDto(
                restaurant.id(),
                restaurant.name(),
                restaurant.coordinate(),
                distance);
    }

    private static RestaurantDetailsDto toDto(Restaurant restaurant) {
        return new RestaurantDetailsDto(
                restaurant.id(),
                restaurant.name(),
                restaurant.type(),
                restaurant.openningHours(),
                restaurant.image(),
                restaurant.coordinate());
    }

    private record Range(double from, double to) {}
}
