package com.weatherapp.service;

import com.weatherapp.dto.WeatherResponse;

public interface OpenMeteoService {

    WeatherResponse.CurrentWeather getCurrentWeather(
            Double latitude,
            Double longitude);
}