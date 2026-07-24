package com.aeromanager.web.controllers;

import com.aeromanager.application.ports.in.AssignCrewPort;
import com.aeromanager.application.ports.in.ManageFlightPort;
import com.aeromanager.application.ports.in.UpdateFlightStatusPort;
import com.aeromanager.domain.entities.Flight;
import com.aeromanager.web.dto.AssignCrewRequest;
import com.aeromanager.web.dto.CreateFlightRequest;
import com.aeromanager.web.dto.FlightResponse;
import com.aeromanager.web.dto.UpdateFlightStatusRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/flights")
@Tag(name = "Flight Management", description = "Endpoints for managing flights")
@RequiredArgsConstructor
public class FlightController {

    private final ManageFlightPort manageFlightPort;
    private final AssignCrewPort assignCrewPort;
    private final UpdateFlightStatusPort updateFlightStatusPort;

    @PostMapping
    @Operation(summary = "Create a new flight")
    public ResponseEntity<FlightResponse> createFlight(@Valid @RequestBody CreateFlightRequest request) {
        Flight flight = manageFlightPort.createFlight(
                request.flightNumber(),
                request.departureAirport(),
                request.arrivalAirport(),
                request.distanceKm(),
                request.aircraftId(),
                request.scheduledDeparture(),
                request.scheduledArrival()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(FlightResponse.fromDomain(flight));
    }

    @GetMapping
    @Operation(summary = "Get all flights")
    public ResponseEntity<List<FlightResponse>> getAllFlights() {
        List<FlightResponse> responses = manageFlightPort.getAllFlights().stream()
                .map(FlightResponse::fromDomain)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get flight by ID")
    public ResponseEntity<FlightResponse> getFlightById(@PathVariable Long id) {
        Flight flight = manageFlightPort.getFlightById(id);
        return ResponseEntity.ok(FlightResponse.fromDomain(flight));
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "Update flight status")
    public ResponseEntity<FlightResponse> updateFlightStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateFlightStatusRequest request) {
        Flight flight = updateFlightStatusPort.updateStatus(id, request.action());
        return ResponseEntity.ok(FlightResponse.fromDomain(flight));
    }

    @PostMapping("/{id}/crew")
    @Operation(summary = "Assign crew to flight")
    public ResponseEntity<FlightResponse> assignCrew(
            @PathVariable Long id,
            @Valid @RequestBody AssignCrewRequest request) {
        Flight flight = assignCrewPort.assignCrewToFlight(id, request.crewMemberId());
        return ResponseEntity.ok(FlightResponse.fromDomain(flight));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete flight")
    public ResponseEntity<Void> deleteFlight(@PathVariable Long id) {
        manageFlightPort.deleteFlight(id);
        return ResponseEntity.noContent().build();
    }
}
