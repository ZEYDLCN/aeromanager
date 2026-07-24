package com.aeromanager.domain.enums;

import lombok.Getter;

@Getter
public enum AircraftType {
    A320("Airbus A320", 180, 4),
    A330("Airbus A330", 300, 8),
    B737("Boeing 737", 189, 4),
    B777("Boeing 777", 396, 10);

    private final String fullName;
    private final int capacity;
    private final int requiredCabinCrew;

    AircraftType(String fullName, int capacity, int requiredCabinCrew) {
        this.fullName = fullName;
        this.capacity = capacity;
        this.requiredCabinCrew = requiredCabinCrew;
    }
}
