package com.weatherapp.scheduler;

import com.weatherapp.service.WeatherService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class WeatherScheduler {

    private final WeatherService weatherService;

    @Scheduled(cron = "0 */30 * * * *")
    public void runWeatherJob() {

        weatherService.processWeatherFiles();
    }
}