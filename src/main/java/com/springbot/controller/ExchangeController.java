package com.springbot.controller;

import com.springbot.service.ExchangeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ExchangeController {

    private final ExchangeService exchangeService;

    public ExchangeController(ExchangeService exchangeService) {
        this.exchangeService = exchangeService;
    }

    @GetMapping("/api/exchange")
    public String getExchangeRates() {
        return exchangeService.getExchangeRates();
    }
}
