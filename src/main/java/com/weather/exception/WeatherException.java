package com.weather.exception;

/**
 * Custom exception class for weather API related errors
 */
public class WeatherException extends Exception {
    
    public WeatherException(String message) {
        super(message);
    }
    
    public WeatherException(String message, Throwable cause) {
        super(message, cause);
    }
}
