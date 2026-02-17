package com.example.configserver;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class RootController {

    @GetMapping(value = "/", produces = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> index() {
        return Map.of(
                "message", "Spring Cloud Config Server",
                "usage", "Request config by application name and profile, e.g.:",
                "examples", Map.of(
                        "service-a default", "http://localhost:8888/service-a/default",
                        "service-a dev", "http://localhost:8888/service-a/dev",
                        "service-b default", "http://localhost:8888/service-b/default",
                        "service-b dev", "http://localhost:8888/service-b/dev"
                )
        );
    }
}
