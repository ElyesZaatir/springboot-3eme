package com.springbot.controller;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/health")
public class HealthController {

    @GetMapping
    public Map<String, String> checkHealth() {
        return Map.of(
            "status", "UP",
            "timestamp", java.time.Instant.now().toString()
        );
    }
}
