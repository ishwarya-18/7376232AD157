package com.logging_middleware;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    private final LogService logService;

    public TestController(LogService logService) {
        this.logService = logService;
    }

    @GetMapping("/test-log")
    public String testLog() {
        logService.Log(
                "backend",
                "info",
                "controller",
                "Test logging middleware API called"
        );

        return "Logging middleware working";
    }
}