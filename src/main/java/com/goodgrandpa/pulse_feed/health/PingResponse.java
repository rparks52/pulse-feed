package com.goodgrandpa.pulse_feed.health;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

public record PingResponse(String service, String status, Instant timestamp) { }
