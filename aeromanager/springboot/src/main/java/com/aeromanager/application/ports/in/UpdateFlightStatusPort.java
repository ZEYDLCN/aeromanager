package com.aeromanager.application.ports.in;

import com.aeromanager.domain.entities.Flight;

public interface UpdateFlightStatusPort {
    Flight updateStatus(Long flightId, String action);
}
