package com.aeromanager.domain.valueobjects;

import com.aeromanager.domain.enums.WeatherSeverity;
import java.time.LocalDateTime;

public record WeatherCondition(WeatherSeverity severity, String description, String affectedAirport, LocalDateTime timestamp) {
    public boolean isDangerous() {
        return severity == WeatherSeverity.DANGER || severity == WeatherSeverity.WARNING;
    }
}
