package com.aeromanager.domain.enums;

import lombok.Getter;

@Getter
public enum WeatherSeverity {
    NORMAL(1, "Normal weather conditions"),
    ADVISORY(2, "Weather advisory in effect"),
    WARNING(3, "Weather warning, approach with caution"),
    DANGER(4, "Dangerous weather conditions, avoid operation");

    private final int level;
    private final String description;

    WeatherSeverity(int level, String description) {
        this.level = level;
        this.description = description;
    }
}
