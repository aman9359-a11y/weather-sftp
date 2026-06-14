package com.weatherapp.service;

import com.weatherapp.entity.WeatherData;

public interface WeatherService {

    void processWeatherFiles();

    WeatherData getLatestWeather(String city);
}