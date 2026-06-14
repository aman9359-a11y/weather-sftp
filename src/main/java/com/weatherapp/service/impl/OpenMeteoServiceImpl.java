package com.weatherapp.service.impl;

import com.weatherapp.dto.WeatherResponse;
import com.weatherapp.service.OpenMeteoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@RequiredArgsConstructor
public class OpenMeteoServiceImpl implements OpenMeteoService {

    private final WebClient webClient;

    @Override
    public WeatherResponse.CurrentWeather getCurrentWeather(
            Double latitude,
            Double longitude) {

        WeatherResponse response = webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .scheme("https")
                        .host("api.open-meteo.com")
                        .path("/v1/forecast")
                        .queryParam("latitude", latitude)
                        .queryParam("longitude", longitude)
                        .queryParam("current_weather", true)
                        .build())
                .retrieve()
                .bodyToMono(WeatherResponse.class)
                .block();

        return response.getCurrent_weather();
    }
}