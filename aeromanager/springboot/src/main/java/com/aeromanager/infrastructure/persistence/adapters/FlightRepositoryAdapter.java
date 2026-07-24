package com.aeromanager.infrastructure.persistence.adapters;

import com.aeromanager.application.ports.out.FlightRepository;
import com.aeromanager.domain.entities.Flight;
import com.aeromanager.infrastructure.persistence.mappers.FlightMapper;
import com.aeromanager.infrastructure.persistence.repositories.FlightJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class FlightRepositoryAdapter implements FlightRepository {
    private final FlightJpaRepository repository;
    private final FlightMapper mapper;

    public FlightRepositoryAdapter(FlightJpaRepository repository, FlightMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Flight save(Flight flight) {
        return mapper.toDomain(repository.save(mapper.toEntity(flight)));
    }

    @Override
    public Optional<Flight> findById(Long id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Flight> findAll() {
        return repository.findAll().stream().map(mapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public List<Flight> findByRouteContainingAirport(String airportCode) {
        return repository.findByDepartureAirportOrArrivalAirport(airportCode, airportCode).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
