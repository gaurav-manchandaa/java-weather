package com.weather.service;

import com.weather.exception.WeatherException;
import com.weather.model.WeatherData;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * Service class for handling weather API requests and responses
 */
public class WeatherService {
    
    private static final String BASE_URL = "http://api.openweathermap.org/data/2.5/weather";
    private static final String API_KEY = "YOUR_API_KEY_HERE"; // Replace with your actual API key
    
    /**
     * Fetches weather data for the specified city
     * 
     * @param cityName the name of the city
     * @return WeatherData object containing weather information
     * @throws WeatherException if API request fails or city not found
     */
    public WeatherData getWeatherByCity(String cityName) throws WeatherException {
        if (cityName == null || cityName.trim().isEmpty()) {
            throw new WeatherException("City name cannot be empty");
        }
        
        if (API_KEY.equals("YOUR_API_KEY_HERE")) {
            throw new WeatherException("Please set your OpenWeatherMap API key in WeatherService.java");
        }
        
        String jsonResponse = makeApiRequest(cityName);
        return parseWeatherData(jsonResponse);
    }
    
    /**
     * Makes HTTP request to OpenWeatherMap API
     * 
     * @param cityName the name of the city
     * @return JSON response as string
     * @throws WeatherException if request fails
     */
    private String makeApiRequest(String cityName) throws WeatherException {
        HttpURLConnection connection = null;
        BufferedReader reader = null;
        
        try {
            // Encode city name to handle special characters
            String encodedCityName = URLEncoder.encode(cityName.trim(), StandardCharsets.UTF_8);
            String urlString = String.format("%s?q=%s&appid=%s&units=metric", 
                                            BASE_URL, encodedCityName, API_KEY);
            
            URL url = new URL(urlString);
            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(10000); // 10 seconds
            connection.setReadTimeout(10000); // 10 seconds
            connection.setRequestProperty("User-Agent", "Java Weather App 1.0");
            
            int responseCode = connection.getResponseCode();
            
            if (responseCode == HttpURLConnection.HTTP_OK) {
                reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                StringBuilder response = new StringBuilder();
                String line;
                
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
                
                return response.toString();
                
            } else if (responseCode == HttpURLConnection.HTTP_NOT_FOUND) {
                throw new WeatherException("City not found: " + cityName);
            } else if (responseCode == HttpURLConnection.HTTP_UNAUTHORIZED) {
                throw new WeatherException("Invalid API key. Please check your OpenWeatherMap API key.");
            } else {
                throw new WeatherException("API request failed with response code: " + responseCode);
            }
            
        } catch (IOException e) {
            throw new WeatherException("Network error: Unable to connect to weather service", e);
        } finally {
            // Clean up resources
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    // Log error if needed
                }
            }
            if (connection != null) {
                connection.disconnect();
            }
        }
    }
    
    /**
     * Parses JSON response and creates WeatherData object
     * 
     * @param jsonResponse JSON response from API
     * @return WeatherData object
     * @throws WeatherException if JSON parsing fails
     */
    private WeatherData parseWeatherData(String jsonResponse) throws WeatherException {
        try {
            JSONObject jsonObject = new JSONObject(jsonResponse);
            
            // Extract city information
            String cityName = jsonObject.getString("name");
            String country = jsonObject.getJSONObject("sys").getString("country");
            
            // Extract main weather data
            JSONObject main = jsonObject.getJSONObject("main");
            double temperature = main.getDouble("temp");
            int humidity = main.getInt("humidity");
            
            // Extract wind data
            JSONObject wind = jsonObject.optJSONObject("wind");
            double windSpeed = (wind != null) ? wind.optDouble("speed", 0.0) : 0.0;
            
            // Extract weather description
            JSONArray weatherArray = jsonObject.getJSONArray("weather");
            JSONObject weather = weatherArray.getJSONObject(0);
            String mainWeather = weather.getString("main");
            String description = weather.getString("description");
            
            return new WeatherData(cityName, country, temperature, humidity, 
                                 windSpeed, description, mainWeather);
            
        } catch (Exception e) {
            throw new WeatherException("Failed to parse weather data", e);
        }
    }
    
    /**
     * Sets the API key (useful for testing or dynamic configuration)
     * 
     * @param apiKey the OpenWeatherMap API key
     */
    public void setApiKey(String apiKey) {
        // This method could be implemented if you want to set API key dynamically
        // For security reasons, the current implementation uses a static field
    }
}
