package com.aeromanager.infrastructure.persistence.mappers;

import com.aeromanager.domain.entities.Flight;
import com.aeromanager.domain.valueobjects.Route;
import com.aeromanager.domain.state.FlightState;
import com.aeromanager.domain.state.*;
import com.aeromanager.infrastructure.persistence.entities.FlightJpaEntity;
import org.springframework.stereotype.Component;
import java.util.stream.Collectors;

@Component
public class FlightMapper {
    private final AircraftMapper aircraftMapper;
    private final CrewMemberMapper crewMemberMapper;

    public FlightMapper(AircraftMapper aircraftMapper, CrewMemberMapper crewMemberMapper) {
        this.aircraftMapper = aircraftMapper;
        this.crewMemberMapper = crewMemberMapper;
    }

    public Flight toDomain(FlightJpaEntity entity) {
        if (entity == null) return null;
        
        FlightState state;
        switch (entity.getState()) {
            case "Boarding": state = new BoardingState(); break;
            case "InFlight": state = new AirborneState(); break;
            case "Completed": state = new CompletedState(); break;
            case "Delayed": state = new DelayedState(); break;
            case "Scheduled":
            default: state = new ScheduledState(); break;
        }

        return Flight.builder()
                .id(entity.getId())
                .flightNumber(entity.getFlightNumber())
                .route(new Route(entity.getDepartureAirport(), entity.getArrivalAirport(), entity.getDistanceKm()))
                .aircraft(aircraftMapper.toDomain(entity.getAircraft()))
                .scheduledDeparture(entity.getScheduledDeparture())
                .scheduledArrival(entity.getScheduledArrival())
                .state(state)
                .assignedCrew(entity.getAssignedCrew().stream()
                        .map(crewMemberMapper::toDomain)
                        .collect(Collectors.toList()))
                .build();
    }

    public FlightJpaEntity toEntity(Flight domain) {
        if (domain == null) return null;
        return FlightJpaEntity.builder()
                .id(domain.getId())
                .flightNumber(domain.getFlightNumber())
                .departureAirport(domain.getRoute().departureAirport())
                .arrivalAirport(domain.getRoute().arrivalAirport())
                .distanceKm(domain.getRoute().distanceKm())
                .aircraft(aircraftMapper.toEntity(domain.getAircraft()))
                .scheduledDeparture(domain.getScheduledDeparture())
                .scheduledArrival(domain.getScheduledArrival())
                .state(domain.getState().getStateName())
                .assignedCrew(domain.getAssignedCrew().stream()
                        .map(crewMemberMapper::toEntity)
                        .collect(Collectors.toList()))
                .build();
    }
}
