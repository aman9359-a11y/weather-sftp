package com.weatherapp.service.impl;

import com.weatherapp.dto.GeocodingResponse;
import com.weatherapp.service.GeocodingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@RequiredArgsConstructor
public class GeocodingServiceImpl implements GeocodingService {

    private final WebClient webClient;

    @Override
    public GeocodingResponse.Result getCoordinates(String city) {

        GeocodingResponse response = webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .scheme("https")
                        .host("geocoding-api.open-meteo.com")
                        .path("/v1/search")
                        .queryParam("name", city.split(",")[0].trim())
                        .build())
                .retrieve()
                .bodyToMono(GeocodingResponse.class)
                .block();

        if (response == null ||
                response.getResults() == null ||
                response.getResults().isEmpty()) {
            return null;
        }

        return response.getResults().get(0);
    }
}