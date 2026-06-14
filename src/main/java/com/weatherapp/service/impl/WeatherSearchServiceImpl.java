package com.weatherapp.service.impl;

import com.weatherapp.dto.WeatherSearchRequest;
import com.weatherapp.dto.WeatherSearchResponse;
import com.weatherapp.entity.WeatherData;
import com.weatherapp.repository.WeatherRepository;
import com.weatherapp.service.WeatherSearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WeatherSearchServiceImpl
        implements WeatherSearchService {

    private final WeatherRepository weatherRepository;

    @Override
    public List<WeatherSearchResponse> search(
            WeatherSearchRequest request) {

        LocalDate searchDate =
                LocalDate.parse(request.getDate());

        List<WeatherData> records =
                weatherRepository.findByCityAndDate(
                        request.getCityName(),
                        searchDate);

        return records.stream()
                .map(record ->
                        WeatherSearchResponse.builder()
                                .cityName(record.getCityName())
                                .latitude(record.getLatitude())
                                .longitude(record.getLongitude())
                                .temperature(record.getTemperature())
                                .timestamp(record.getTimestamp())
                                .build())
                .toList();
    }
}