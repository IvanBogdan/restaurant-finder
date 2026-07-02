package com.bogdanov.restaurantfinder.exception;

import com.bogdanov.restaurantfinder.dto.ErrorDto;
import com.bogdanov.restaurantfinder.dto.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ResponseStatus(NOT_FOUND)
    @ExceptionHandler(RestaurantNotFoundException.class)
    public ErrorResponse handleRestaurantNotFound(RestaurantNotFoundException ex) {
        return new ErrorResponse(List.of(new ErrorDto(ex.getMessage())));
    }

    @ResponseStatus(BAD_REQUEST)
    @ExceptionHandler({
            MethodArgumentNotValidException.class
    })
    public ErrorResponse handleBadRequest(MethodArgumentNotValidException ex) {
        final var errors = Stream.concat(
                ex.getGlobalErrors().stream()
                        .map(error -> new ErrorDto(error.getDefaultMessage())),
                ex.getFieldErrors().stream()
                        .map(error -> new ErrorDto(error.getDefaultMessage(), Optional.of(error.getField()))))
                .toList();
        return new ErrorResponse(errors);
    }
}
