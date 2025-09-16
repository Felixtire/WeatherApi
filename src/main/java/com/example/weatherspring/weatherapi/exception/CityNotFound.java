package com.example.weatherspring.weatherapi.exception;

public class CityNotFound extends RuntimeException {
    public CityNotFound(String message) {
        super(message);
    }
}
