package com.aeromanager.domain.valueobjects;

public record Route(String departureAirport, String arrivalAirport, int distanceKm) {
    public Route {
        if (departureAirport == null || !departureAirport.matches("^[A-Z]{3}$")) {
            throw new IllegalArgumentException("Departure airport must be a 3-letter uppercase IATA code");
        }
        if (arrivalAirport == null || !arrivalAirport.matches("^[A-Z]{3}$")) {
            throw new IllegalArgumentException("Arrival airport must be a 3-letter uppercase IATA code");
        }
        if (distanceKm <= 0) {
            throw new IllegalArgumentException("Distance must be greater than 0");
        }
    }

    public boolean isShortHaul() {
        return distanceKm <= 3000;
    }

    public boolean isLongHaul() {
        return distanceKm > 3000;
    }
}
