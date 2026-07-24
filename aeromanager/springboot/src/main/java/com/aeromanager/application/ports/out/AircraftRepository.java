package com.aeromanager.application.ports.out;

import com.aeromanager.domain.entities.Aircraft;
import java.util.List;
import java.util.Optional;

public interface AircraftRepository {
    Aircraft save(Aircraft aircraft);
    Optional<Aircraft> findById(Long id);
    List<Aircraft> findAll();
}
