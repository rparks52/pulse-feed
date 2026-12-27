package com.goodgrandpa.pulse_feed.health;

import java.time.Instant;

public record PingResponse(String service, String status, Instant timestamp) { }
