package com.shopivo.product.config;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Map;

@RestController
public class HealthController {

    @GetMapping("/")
    public Map<String, String> init() {
        return Map.of(
                "status", "ok",
                "message", "Welcome to Shopivo Product API",
                "service", "shopivo-product-service",
                "language", "Java",
                "database", "PostgresSQL",
                "framework", "Spring Boot");
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("service", "shopivo-product-service", "status", "ok");
    }
}
