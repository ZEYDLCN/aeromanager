package com.aeromanager.domain.enums;

import lombok.Getter;

@Getter
public enum CrewRole {
    CAPTAIN("Captain"),
    FIRST_OFFICER("First Officer"),
    CABIN_CHIEF("Cabin Chief"),
    CABIN_CREW("Cabin Crew");

    private final String displayName;

    CrewRole(String displayName) {
        this.displayName = displayName;
    }
}
