package com.schedular.logging;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class LogService {

    private static final String LOG_URL =
            "http://20.244.56.144/evaluation-service/logs";

    public void Log(String stack,
                    String level,
                    String packageName,
                    String message) {

        RestTemplate restTemplate = new RestTemplate();

        Map<String, String> body = new HashMap<>();

        body.put("stack", stack);
        body.put("level", level);
        body.put("package", packageName);
        body.put("message", message);

        try {
            restTemplate.postForObject(LOG_URL, body, String.class);
        } catch (Exception e) {

        }
    }
}