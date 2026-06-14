package com.weatherapp.controller;

import com.weatherapp.dto.WeatherSearchRequest;
import com.weatherapp.dto.WeatherSearchResponse;
import com.weatherapp.service.WeatherSearchService;
import com.weatherapp.service.WeatherService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/weather")
@RequiredArgsConstructor
public class WeatherController {

    private final WeatherSearchService weatherSearchService;
    private final WeatherService weatherService;

    // -------------------------
    // 1. SEARCH API (already working)
    // -------------------------
    @PostMapping("/search")
    public List<WeatherSearchResponse> searchWeather(
            @RequestBody WeatherSearchRequest request) {

        return weatherSearchService.search(request);
    }

    // -------------------------
    // 2. INGESTION API (MISSING - FIXED)
    // -------------------------
    @PostMapping("/fetch")
    public String fetchWeatherData() {

        weatherService.processWeatherFiles();

        return "Weather ingestion started successfully";
    }

    @GetMapping("/{city}/temperature")
    public Double getTemperature(@PathVariable String city) {
        return weatherService.getLatestWeather(city).getTemperature();
    }
}