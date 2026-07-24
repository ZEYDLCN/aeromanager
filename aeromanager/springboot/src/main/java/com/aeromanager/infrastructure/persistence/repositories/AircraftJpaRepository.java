package com.aeromanager.infrastructure.persistence.repositories;

import com.aeromanager.infrastructure.persistence.entities.AircraftJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AircraftJpaRepository extends JpaRepository<AircraftJpaEntity, Long> {
}
