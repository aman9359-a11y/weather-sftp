package com.weatherapp.service.impl;

import com.weatherapp.entity.WeatherData;
import com.weatherapp.repository.WeatherRepository;
import com.weatherapp.service.WeatherService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WeatherServiceImpl implements WeatherService {

    private final WeatherRepository weatherRepository;

    @Override
    public void processWeatherFiles() {
        // your existing ingestion logic here
    }

    @Override
    public WeatherData getLatestWeather(String city) {

        List<WeatherData> data =
                weatherRepository.findByCityNameIgnoreCase(city);

        return data.stream()
                .max(Comparator.comparing(WeatherData::getTimestamp))
                .orElseThrow(() -> new RuntimeException("City not found: " + city));
    }
}