package com.weatherapp.service;

import com.weatherapp.dto.GeocodingResponse;

public interface GeocodingService {

    GeocodingResponse.Result getCoordinates(String city);
}