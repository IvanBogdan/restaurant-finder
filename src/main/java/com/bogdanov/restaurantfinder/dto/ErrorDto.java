package com.bogdanov.restaurantfinder.dto;

import java.util.Optional;

import static java.util.Optional.empty;

public record ErrorDto(
        String error,
        Optional<String> field) {

    public ErrorDto(String error) {
        this(error, empty());
    }
}
