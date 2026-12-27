package com.somilsharma.websitebackend.service;

import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class RateLimiter {
    private final Map<String, List<Instant>> requests  = new ConcurrentHashMap<>();

    public synchronized boolean isAllowed(String ip) {
        Instant cutoff = Instant.now().minus(Duration.ofDays(1));
        List<Instant> times = requests.computeIfAbsent(
                ip, k -> new ArrayList<>()
        );
        times.removeIf(instant -> instant.isBefore(cutoff));
        if (times.size() >= 3) {
            return false;
        }
        times.add(Instant.now());
        return true;
    }
}
