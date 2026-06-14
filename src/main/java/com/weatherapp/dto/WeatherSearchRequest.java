package com.weatherapp.dto;

import lombok.Data;

@Data
public class WeatherSearchRequest {

    private String cityName;
    private String date;
}