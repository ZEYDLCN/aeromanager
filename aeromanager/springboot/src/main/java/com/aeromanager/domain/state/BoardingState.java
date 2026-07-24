package com.aeromanager.domain.state;

import com.aeromanager.domain.entities.Flight;
import com.aeromanager.domain.exceptions.InvalidFlightStateException;

public class BoardingState implements FlightState {
    @Override
    public void board(Flight flight) {
        throw new InvalidFlightStateException(getStateName(), "board");
    }

    @Override
    public void takeoff(Flight flight) {
        flight.setState(new AirborneState());
    }

    @Override
    public void complete(Flight flight) {
        throw new InvalidFlightStateException(getStateName(), "complete");
    }

    @Override
    public void delay(Flight flight) {
        flight.setState(new DelayedState());
    }

    @Override
    public String getStateName() {
        return "BOARDING";
    }
}
