package com.weather;

import com.weather.exception.WeatherException;
import com.weather.model.WeatherData;
import com.weather.service.WeatherService;

import java.util.Scanner;

/**
 * Console-based weather application
 */
public class WeatherAppConsole {
    
    private final WeatherService weatherService;
    private final Scanner scanner;
    
    public WeatherAppConsole() {
        this.weatherService = new WeatherService();
        this.scanner = new Scanner(System.in);
    }
    
    /**
     * Main entry point for the console application
     */
    public static void main(String[] args) {
        WeatherAppConsole app = new WeatherAppConsole();
        app.run();
    }
    
    /**
     * Main application loop
     */
    public void run() {
        printWelcomeMessage();
        
        while (true) {
            try {
                String cityName = getCityNameFromUser();
                
                if (cityName.equalsIgnoreCase("quit") || cityName.equalsIgnoreCase("exit")) {
                    printGoodbyeMessage();
                    break;
                }
                
                displayWeatherData(cityName);
                
            } catch (Exception e) {
                System.err.println("An unexpected error occurred: " + e.getMessage());
            }
            
            System.out.println(); // Empty line for better readability
        }
        
        scanner.close();
    }
    
    /**
     * Prints welcome message and instructions
     */
    private void printWelcomeMessage() {
        System.out.println("=".repeat(50));
        System.out.println("        JAVA WEATHER APPLICATION");
        System.out.println("=".repeat(50));
        System.out.println("Get real-time weather information for any city!");
        System.out.println("Type 'quit' or 'exit' to close the application.");
        System.out.println("-".repeat(50));
    }
    
    /**
     * Gets city name input from user
     * 
     * @return the city name entered by user
     */
    private String getCityNameFromUser() {
        System.out.print("Enter city name: ");
        return scanner.nextLine().trim();
    }
    
    /**
     * Fetches and displays weather data for the specified city
     * 
     * @param cityName the name of the city
     */
    private void displayWeatherData(String cityName) {
        try {
            System.out.println("Fetching weather data for " + cityName + "...");
            
            WeatherData weatherData = weatherService.getWeatherByCity(cityName);
            
            displayFormattedWeatherInfo(weatherData);
            
        } catch (WeatherException e) {
            handleWeatherException(e);
        }
    }
    
    /**
     * Displays formatted weather information
     * 
     * @param weatherData the weather data to display
     */
    private void displayFormattedWeatherInfo(WeatherData weatherData) {
        System.out.println("\n" + "=".repeat(40));
        System.out.printf("  Weather in %s, %s%n", weatherData.getCityName(), weatherData.getCountry());
        System.out.println("=".repeat(40));
        System.out.printf("🌡️  Temperature: %.1f°C%n", weatherData.getTemperature());
        System.out.printf("💧 Humidity: %d%%%n", weatherData.getHumidity());
        System.out.printf("💨 Wind Speed: %.1f m/s%n", weatherData.getWindSpeed());
        System.out.printf("☁️  Conditions: %s%n", capitalizeWords(weatherData.getDescription()));
        System.out.printf("📊 Weather: %s%n", weatherData.getMainWeather());
        System.out.println("=".repeat(40));
    }
    
    /**
     * Handles weather-related exceptions and displays appropriate error messages
     * 
     * @param e the WeatherException to handle
     */
    private void handleWeatherException(WeatherException e) {
        System.err.println("\n❌ Error: " + e.getMessage());
        
        String message = e.getMessage().toLowerCase();
        
        if (message.contains("city not found")) {
            System.out.println("💡 Tip: Please check the spelling and try again.");
            System.out.println("   You can also try adding the country code (e.g., 'London,UK')");
        } else if (message.contains("api key")) {
            System.out.println("💡 Setup required:");
            System.out.println("   1. Get a free API key from https://openweathermap.org/api");
            System.out.println("   2. Replace 'YOUR_API_KEY_HERE' in WeatherService.java with your actual API key");
        } else if (message.contains("network")) {
            System.out.println("💡 Tip: Please check your internet connection and try again.");
        }
    }
    
    /**
     * Capitalizes each word in a string
     * 
     * @param text the text to capitalize
     * @return capitalized text
     */
    private String capitalizeWords(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        
        StringBuilder result = new StringBuilder();
        String[] words = text.split(" ");
        
        for (int i = 0; i < words.length; i++) {
            if (i > 0) {
                result.append(" ");
            }
            
            String word = words[i];
            if (!word.isEmpty()) {
                result.append(Character.toUpperCase(word.charAt(0)));
                if (word.length() > 1) {
                    result.append(word.substring(1).toLowerCase());
                }
            }
        }
        
        return result.toString();
    }
    
    /**
     * Prints goodbye message
     */
    private void printGoodbyeMessage() {
        System.out.println("\nThank you for using Java Weather App! 🌤️");
        System.out.println("Stay safe and have a great day!");
    }
}
