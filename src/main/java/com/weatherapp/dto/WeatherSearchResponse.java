package com.weatherapp.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class WeatherSearchResponse {

    private String cityName;
    private Double latitude;
    private Double longitude;
    private Double temperature;
    private LocalDateTime timestamp;
}