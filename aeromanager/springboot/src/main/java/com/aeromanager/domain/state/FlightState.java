package com.aeromanager.domain.state;

import com.aeromanager.domain.entities.Flight;

public interface FlightState {
    void board(Flight flight);
    void takeoff(Flight flight);
    void complete(Flight flight);
    void delay(Flight flight);
    String getStateName();
}
