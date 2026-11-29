package com.springbot.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class WeatherService {

    private final RestClient restClient = RestClient.create();

    public String getWeather() {
        return restClient.get()
                .uri("https://api.open-meteo.com/v1/forecast?latitude=36.8&longitude=10.18&current=temperature_2m,relative_humidity_2m,wind_speed_10m")
                .retrieve()
                .body(String.class);
    }
}
