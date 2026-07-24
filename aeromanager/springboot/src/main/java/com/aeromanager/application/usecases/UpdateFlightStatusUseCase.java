package com.aeromanager.application.usecases;

import com.aeromanager.application.ports.in.UpdateFlightStatusPort;
import com.aeromanager.application.ports.out.FlightRepository;
import com.aeromanager.domain.entities.Flight;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class UpdateFlightStatusUseCase implements UpdateFlightStatusPort {

    private final FlightRepository flightRepository;

    @Override
    public Flight updateStatus(Long flightId, String action) {
        log.info("Updating status for flight {} with action: {}", flightId, action);
        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() -> new RuntimeException("Flight not found with ID: " + flightId));

        switch (action.toLowerCase()) {
            case "board":
                flight.board();
                break;
            case "takeoff":
                flight.takeoff();
                break;
            case "complete":
                flight.complete();
                break;
            case "delay":
                flight.delay();
                break;
            default:
                throw new IllegalArgumentException("Unknown action: " + action);
        }

        return flightRepository.save(flight);
    }
}
