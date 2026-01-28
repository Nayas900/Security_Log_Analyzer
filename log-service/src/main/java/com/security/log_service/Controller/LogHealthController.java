package com.security.log_service.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LogHealthController {

    @GetMapping("/api/logs/health")
    public String health() {
        return "Log Service is running 🚀";
    }
}