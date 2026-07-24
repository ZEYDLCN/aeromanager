package com.aeromanager.infrastructure.persistence.adapters;

import com.aeromanager.application.ports.out.AircraftRepository;
import com.aeromanager.domain.entities.Aircraft;
import com.aeromanager.infrastructure.persistence.mappers.AircraftMapper;
import com.aeromanager.infrastructure.persistence.repositories.AircraftJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class AircraftRepositoryAdapter implements AircraftRepository {
    private final AircraftJpaRepository repository;
    private final AircraftMapper mapper;

    public AircraftRepositoryAdapter(AircraftJpaRepository repository, AircraftMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Aircraft save(Aircraft aircraft) {
        return mapper.toDomain(repository.save(mapper.toEntity(aircraft)));
    }

    @Override
    public Optional<Aircraft> findById(Long id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Aircraft> findAll() {
        return repository.findAll().stream().map(mapper::toDomain).collect(Collectors.toList());
    }
}
