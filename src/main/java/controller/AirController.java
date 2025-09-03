package com.example.airquality.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.LinkedHashMap;

@RestController
@RequestMapping("/api")
public class AirController {

    @Autowired
    private RestTemplate restTemplate;

    private final String API_KEY = "d5ed23f2e4a7eefaabd435f60018e180"; // Replace with your OpenWeatherMap API key

    // -----------------------
    // Test local message
    // -----------------------
    @GetMapping("/hello")
    public String sayHello() {
        return "Hello from AirController!";
    }

    // -----------------------
    // /geo endpoint: returns lat/lon for any city using OpenWeatherMap Geocoding API
    // -----------------------
    @GetMapping("/geo")
    public Object getCoordinates(
            @RequestParam String city,
            @RequestParam(required = false, defaultValue = "IN") String country,
            @RequestParam(required = false, defaultValue = "") String state) {

        try {
            // Fixed URL construction with conditional commas
            String geoUrl = "http://api.openweathermap.org/geo/1.0/direct?q="
                    + city
                    + (state.isEmpty() ? "" : "," + state)
                    + (country.isEmpty() ? "" : "," + country)
                    + "&limit=1&appid=" + API_KEY;

            Object[] geoResponse = restTemplate.getForObject(geoUrl, Object[].class);
            if (geoResponse == null || geoResponse.length == 0) {
                return new ErrorResponse("City not found");
            }

            LinkedHashMap firstResult = (LinkedHashMap) geoResponse[0];
            double lat = ((Number) firstResult.get("lat")).doubleValue();
            double lon = ((Number) firstResult.get("lon")).doubleValue();

            return new Coordinates(lat, lon);

        } catch (Exception e) {
            return new ErrorResponse("Failed to fetch coordinates: " + e.getMessage());
        }
    }

    // -----------------------
    // /aqi endpoint: returns AQI for given lat/lon
    // -----------------------
    @GetMapping("/aqi")
    public Object getAQI(
            @RequestParam double lat,
            @RequestParam double lon) {

        String apiUrl = "http://api.openweathermap.org/data/2.5/air_pollution?lat="
                + lat + "&lon=" + lon + "&appid=" + API_KEY;

        try {
            return restTemplate.getForObject(apiUrl, String.class);
        } catch(Exception e) {
            return new ErrorResponse("Failed to fetch AQI: " + e.getMessage());
        }
    }

    // -----------------------
    // Helper class for coordinates
    // -----------------------
    static class Coordinates {
        public double lat;
        public double lon;

        public Coordinates(double lat, double lon) {
            this.lat = lat;
            this.lon = lon;
        }
    }

    static class ErrorResponse {
        public String error;
        public ErrorResponse(String error) { this.error = error; }
    }
}
