package com.bogdanov.restaurantfinder.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public record SearchRequest(
        @Min(0)
        @Max(14)
        double x,

        @Min(0)
        @Max(10)
        double y) {
}
