package com.aeromanager.web.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record CreateFlightRequest(
        @NotBlank String flightNumber,
        @NotBlank @Size(min = 3, max = 3) String departureAirport,
        @NotBlank @Size(min = 3, max = 3) String arrivalAirport,
        @Min(1) int distanceKm,
        @NotNull Long aircraftId,
        @NotNull LocalDateTime scheduledDeparture,
        @NotNull LocalDateTime scheduledArrival
) {}
