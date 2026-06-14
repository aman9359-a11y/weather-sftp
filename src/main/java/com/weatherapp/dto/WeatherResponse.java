package com.weatherapp.dto;

import lombok.Data;

@Data
public class WeatherResponse {

    private CurrentWeather current_weather;

    @Data
    public static class CurrentWeather {

        private Double temperature;
        private String time;
    }
}