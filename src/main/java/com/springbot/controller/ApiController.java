package com.springbot.controller;

import com.springbot.model.Product;
import com.springbot.service.ProductService;
import com.springbot.service.ExternalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class ApiController {

    private final ProductService productService;
    private final ExternalService externalService;

    public ApiController(ProductService productService, ExternalService externalService) {
        this.productService = productService;
        this.externalService = externalService;
    }

    // --- Health Check ---
    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> health = new HashMap<>();
        health.put("status", "UP");
        health.put("timestamp", java.time.LocalDateTime.now().toString());
        health.put("version", "1.0.0");
        return ResponseEntity.ok(health);
    }

    // --- Product Endpoints ---
    @GetMapping("/products")
    public ResponseEntity<Map<String, Object>> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("count", products.size());
        response.put("products", products);
        return ResponseEntity.ok(response);
    }

    // --- Product Endpoints ---
    @PostMapping("/products")
    public ResponseEntity<Map<String, Object>> createProduct(@RequestBody Product product) {
        Product created = productService.createProduct(product);
        return ResponseEntity.status(201).body(Map.of(
                "status", "created",
                "product", created
        ));
    }

    // --- External Service Endpoints ----
    @GetMapping("/exchange")
    public ResponseEntity<Map<String, Object>> getExchangeRates() {
        Map<String, Object> data = externalService.getExchangeRates();
        return ResponseEntity.ok(data);
    }

    @GetMapping("/weather")
    public ResponseEntity<Map<String, Object>> getWeather(@RequestParam(required = false) String city) {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("data", externalService.getWeatherData(city != null ? city : "Paris"));
        return ResponseEntity.ok(response);
    }
}
