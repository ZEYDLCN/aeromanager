package com.aeromanager.web.dto;

import com.aeromanager.domain.entities.Flight;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public record FlightResponse(
        Long id,
        String flightNumber,
        String departureAirport,
        String arrivalAirport,
        int distanceKm,
        String aircraftRegistration,
        String aircraftType,
        LocalDateTime scheduledDeparture,
        LocalDateTime scheduledArrival,
        String status,
        List<CrewMemberResponse> assignedCrew
) {
    public static FlightResponse fromDomain(Flight flight) {
        return new FlightResponse(
                flight.getId(),
                flight.getFlightNumber(),
                flight.getRoute().departureAirport(),
                flight.getRoute().arrivalAirport(),
                flight.getRoute().distanceKm(),
                flight.getAircraft() != null ? flight.getAircraft().getRegistration() : null,
                flight.getAircraft() != null ? flight.getAircraft().getType().name() : null,
                flight.getScheduledDeparture(),
                flight.getScheduledArrival(),
                flight.getStateName(),
                flight.getAssignedCrew() != null ? 
                        flight.getAssignedCrew().stream()
                              .map(CrewMemberResponse::fromDomain)
                              .collect(Collectors.toList()) : List.of()
        );
    }
}
