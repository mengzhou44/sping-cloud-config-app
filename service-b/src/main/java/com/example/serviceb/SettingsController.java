package com.example.serviceb;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class SettingsController {

    @Value("${message:Not from config server}")
    private String message;

    @Value("${service-b.name:service-b}")
    private String serviceName;

    @Value("${service-b.description:}")
    private String description;

    @Value("${service-b.cache-size:1000}")
    private int cacheSize;

    @Value("${service-b.batch-size:50}")
    private int batchSize;

    @Value("${service-b.feature-enabled:false}")
    private boolean featureEnabled;

    @Value("${service-b.api-url:}")
    private String apiUrl;

    @Value("${env:default}")
    private String env;

    @GetMapping("/settings")
    public Map<String, Object> settings() {
        return Map.of(
                "message", message,
                "serviceName", serviceName,
                "description", description,
                "cacheSize", cacheSize,
                "batchSize", batchSize,
                "featureEnabled", featureEnabled,
                "apiUrl", apiUrl,
                "env", env
        );
    }
}
