package com.weatherapp.service;

import com.weatherapp.dto.WeatherSearchRequest;
import com.weatherapp.dto.WeatherSearchResponse;

import java.util.List;

public interface WeatherSearchService {

    List<WeatherSearchResponse> search(
            WeatherSearchRequest request);
}