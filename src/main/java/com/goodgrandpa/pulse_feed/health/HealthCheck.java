package com.goodgrandpa.pulse_feed.health;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@RestController
@RequestMapping("/api")
public class HealthCheck {

    private final String appName;

    public HealthCheck(@Value("${spring.application.name}") String appName) {
        this.appName = appName;
    }


    @GetMapping("/ping")
    public ResponseEntity<PingResponse> ping() {
        return ResponseEntity.ok(new PingResponse(appName, "UP", Instant.now()));
    }

}
