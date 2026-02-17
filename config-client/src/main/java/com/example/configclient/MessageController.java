package com.example.configclient;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class MessageController {

    @Value("${message:Not from config server}")
    private String message;

    @Value("${app.name:unknown}")
    private String appName;

    @Value("${env:unknown}")
    private String env;

    @GetMapping("/message")
    public Map<String, String> message() {
        Map<String, String> map = new HashMap<>();
        map.put("message", message);
        map.put("appName", appName);
        map.put("env", env);
        return map;
    }
}
