package com.aeromanager.application.ports.in;

import com.aeromanager.domain.entities.Flight;

public interface AssignCrewPort {
    Flight assignCrewToFlight(Long flightId, Long crewMemberId);
}
