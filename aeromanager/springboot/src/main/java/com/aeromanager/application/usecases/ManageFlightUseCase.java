package com.aeromanager.application.usecases;

import com.aeromanager.application.ports.in.ManageFlightPort;
import com.aeromanager.application.ports.out.AircraftRepository;
import com.aeromanager.application.ports.out.FlightRepository;
import com.aeromanager.domain.entities.Aircraft;
import com.aeromanager.domain.entities.Flight;
import com.aeromanager.domain.valueobjects.Route;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ManageFlightUseCase implements ManageFlightPort {

    private final FlightRepository flightRepository;
    private final AircraftRepository aircraftRepository;

    @Override
    public Flight createFlight(String flightNumber, String departureAirport, String arrivalAirport,
                               int distanceKm, Long aircraftId, LocalDateTime departure, LocalDateTime arrival) {
        log.info("Creating flight {}", flightNumber);
        Route route = new Route(departureAirport, arrivalAirport, distanceKm);
        Aircraft aircraft = aircraftRepository.findById(aircraftId)
                .orElseThrow(() -> new RuntimeException("Aircraft not found with ID: " + aircraftId));
        
        Flight flight = Flight.builder()
                .flightNumber(flightNumber)
                .route(route)
                .aircraft(aircraft)
                .scheduledDeparture(departure)
                .scheduledArrival(arrival)
                .build();
        return flightRepository.save(flight);
    }

    @Override
    public Flight getFlightById(Long id) {
        return flightRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Flight not found with ID: " + id));
    }

    @Override
    public List<Flight> getAllFlights() {
        return flightRepository.findAll();
    }

    @Override
    public void deleteFlight(Long id) {
        log.info("Deleting flight {}", id);
        flightRepository.deleteById(id);
    }
}
