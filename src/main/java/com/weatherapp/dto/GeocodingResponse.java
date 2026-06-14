package com.weatherapp.dto;

import lombok.Data;

import java.util.List;

@Data
public class GeocodingResponse {

    private List<Result> results;

    @Data
    public static class Result {
        private String name;
        private Double latitude;
        private Double longitude;
        private String country;
    }
}