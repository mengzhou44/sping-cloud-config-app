package com.example.servicea;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class SettingsController {

    @Value("${message:Not from config server}")
    private String message;

    @Value("${service-a.name:service-a}")
    private String serviceName;

    @Value("${service-a.description:}")
    private String description;

    @Value("${service-a.timeout:5000}")
    private int timeout;

    @Value("${service-a.max-retries:3}")
    private int maxRetries;

    @Value("${service-a.feature-enabled:false}")
    private boolean featureEnabled;

    @Value("${service-a.endpoint:}")
    private String endpoint;

    @Value("${env:default}")
    private String env;

    @GetMapping("/settings")
    public Map<String, Object> settings() {
        return Map.of(
                "message", message,
                "serviceName", serviceName,
                "description", description,
                "timeout", timeout,
                "maxRetries", maxRetries,
                "featureEnabled", featureEnabled,
                "endpoint", endpoint,
                "env", env
        );
    }
}
