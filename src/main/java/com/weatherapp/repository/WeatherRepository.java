package com.weatherapp.repository;

import com.weatherapp.entity.WeatherData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface WeatherRepository extends JpaRepository<WeatherData, Long> {

    @Query("""
           SELECT w
           FROM WeatherData w
           WHERE LOWER(w.cityName)=LOWER(:cityName)
           AND DATE(w.timestamp)=:date
           """)
    List<WeatherData> findByCityAndDate(
            @Param("cityName") String cityName,
            @Param("date") LocalDate date);

    // 👇 ADD THIS HERE
    List<WeatherData> findByCityNameIgnoreCase(String cityName);
}