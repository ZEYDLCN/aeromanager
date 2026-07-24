package com.aeromanager.infrastructure.persistence.repositories;

import com.aeromanager.infrastructure.persistence.entities.FlightJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FlightJpaRepository extends JpaRepository<FlightJpaEntity, Long> {
    List<FlightJpaEntity> findByDepartureAirportOrArrivalAirport(String dep, String arr);
}
