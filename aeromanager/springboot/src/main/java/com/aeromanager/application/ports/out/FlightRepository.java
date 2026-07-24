package com.aeromanager.application.ports.out;

import com.aeromanager.domain.entities.Flight;
import java.util.List;
import java.util.Optional;

public interface FlightRepository {
    Flight save(Flight flight);
    Optional<Flight> findById(Long id);
    List<Flight> findAll();
    List<Flight> findByRouteContainingAirport(String airportCode);
    void deleteById(Long id);
}
