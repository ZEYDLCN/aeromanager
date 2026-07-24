package com.aeromanager.domain.valueobjects;

import java.time.Duration;
import java.time.LocalDateTime;

public record DutyPeriod(LocalDateTime startTime, LocalDateTime endTime, double flightHours) {
    public DutyPeriod {
        if (startTime == null || endTime == null) {
            throw new IllegalArgumentException("Start time and end time must not be null");
        }
        if (!endTime.isAfter(startTime)) {
            throw new IllegalArgumentException("End time must be after start time");
        }
        if (flightHours < 0) {
            throw new IllegalArgumentException("Flight hours cannot be negative");
        }
    }

    public double getDurationHours() {
        Duration duration = Duration.between(startTime, endTime);
        return duration.toMinutes() / 60.0;
    }
}
