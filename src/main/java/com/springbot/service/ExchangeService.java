package com.springbot.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class ExchangeService {

    private final RestClient restClient;

    public ExchangeService() {
        this.restClient = RestClient.create();
    }

    public String getExchangeRates() {
        return restClient.get()
                .uri("https://api.frankfurter.dev/v1/latest?base=EUR")
                .retrieve()
                .body(String.class);
    }
}
