package com.weather.model;

/**
 * Data model class representing weather information for a city
 */
public class WeatherData {
    private String cityName;
    private String country;
    private double temperature;
    private int humidity;
    private double windSpeed;
    private String description;
    private String mainWeather;
    
    public WeatherData() {}
    
    public WeatherData(String cityName, String country, double temperature, 
                      int humidity, double windSpeed, String description, String mainWeather) {
        this.cityName = cityName;
        this.country = country;
        this.temperature = temperature;
        this.humidity = humidity;
        this.windSpeed = windSpeed;
        this.description = description;
        this.mainWeather = mainWeather;
    }
    
    // Getters and Setters
    public String getCityName() {
        return cityName;
    }
    
    public void setCityName(String cityName) {
        this.cityName = cityName;
    }
    
    public String getCountry() {
        return country;
    }
    
    public void setCountry(String country) {
        this.country = country;
    }
    
    public double getTemperature() {
        return temperature;
    }
    
    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }
    
    public int getHumidity() {
        return humidity;
    }
    
    public void setHumidity(int humidity) {
        this.humidity = humidity;
    }
    
    public double getWindSpeed() {
        return windSpeed;
    }
    
    public void setWindSpeed(double windSpeed) {
        this.windSpeed = windSpeed;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getMainWeather() {
        return mainWeather;
    }
    
    public void setMainWeather(String mainWeather) {
        this.mainWeather = mainWeather;
    }
    
    @Override
    public String toString() {
        return String.format("Weather in %s, %s:%n" +
                           "Temperature: %.1f°C%n" +
                           "Humidity: %d%%%n" +
                           "Wind Speed: %.1f m/s%n" +
                           "Conditions: %s (%s)",
                           cityName, country, temperature, humidity, windSpeed, mainWeather, description);
    }
}
