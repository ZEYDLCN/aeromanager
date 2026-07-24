package com.aeromanager.application.ports.in;

import com.aeromanager.domain.entities.Flight;
import java.time.LocalDateTime;
import java.util.List;

public interface ManageFlightPort {
    Flight createFlight(String flightNumber, String departureAirport, String arrivalAirport,
                        int distanceKm, Long aircraftId, LocalDateTime departure, LocalDateTime arrival);
    Flight getFlightById(Long id);
    List<Flight> getAllFlights();
    void deleteFlight(Long id);
}
