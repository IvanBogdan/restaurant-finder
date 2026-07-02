package com.bogdanov.restaurantfinder.dto;

import java.util.List;

public record ErrorResponse(
        List<ErrorDto> errors) {
}
