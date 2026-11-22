package com.springbot.service;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Service
public class ExternalService {

    private final RestTemplate restTemplate;

    public ExternalService() {
        this.restTemplate = new RestTemplate();
    }

    public Map<String, Object> getExchangeRates() {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.set("Accept", "application/json");
            HttpEntity<String> request = new HttpEntity<>(headers);

            String url = "https://cdn.jsdelivr.net/gh/fawazahmed0/exchange-rate@v1/change/json";

            ResponseEntity<String> response = restTemplate.exchange(
                    url, HttpMethod.GET, request, String.class);

            if (response.getStatusCode() == HttpStatus.OK) {
                Map<String, Object> result = new HashMap<>();
                result.put("success", true);
                result.put("timestamp", LocalDate.now().toString());
                result.put("data", response.getBody());
                return result;
            }
        } catch (Exception e) {
            // If external service is unavailable, return sample data
            return getSampleData();
        }

        return getSampleData();
    }

    public Map<String, Object> getSampleData() {
        Map<String, Object> sample = new HashMap<>();
        sample.put("success", true);
        sample.put("timestamp", LocalDate.now().toString());
        sample.put("data", Map.of(
                "USD", Map.of("EUR", 0.92, "GBP", 0.79, "JPY", 149.50, "CAD", 1.36, "AUD", 1.53),
                "EUR", Map.of("USD", 1.09, "GBP", 0.86, "JPY", 162.50, "CAD", 1.48, "AUD", 1.66),
                "GBP", Map.of("USD", 1.15, "EUR", 1.16, "JPY", 189.25, "CAD", 1.72, "AUD", 1.94)
        ));
        return sample;
    }

    public Map<String, Object> getWeatherData(String city) {
        try {
            String url = "http://api.openweathermap.org/data/2.5/weather?q=" + city + "&appid=demo&units=metric";
            ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);

            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                Map<String, Object> result = new HashMap<>();
                result.put("success", true);
                result.put("data", response.getBody());
                return result;
            }
        } catch (Exception e) {
            // Return sample data
        }

        return getSampleWeather();
    }

    private Map<String, Object> getSampleWeather() {
        Map<String, Object> sample = new HashMap<>();
        sample.put("success", true);
        Map<String, Object> weather = new HashMap<>();
        weather.put("city", "Demo City");
        weather.put("temperature", 22.5);
        weather.put("description", "Clear Sky");
        weather.put("humidity", 45);
        weather.put("wind_speed", 12.3);
        weather.put("icon", "https://openweathermap.org/img/wn/01d@2x.png");
        sample.put("data", weather);
        return sample;
    }
}
