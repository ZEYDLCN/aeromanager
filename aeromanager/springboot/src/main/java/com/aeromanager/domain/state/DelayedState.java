package com.aeromanager.domain.state;

import com.aeromanager.domain.entities.Flight;
import com.aeromanager.domain.exceptions.InvalidFlightStateException;

public class DelayedState implements FlightState {
    @Override
    public void board(Flight flight) {
        flight.setState(new BoardingState());
    }

    @Override
    public void takeoff(Flight flight) {
        throw new InvalidFlightStateException(getStateName(), "takeoff");
    }

    @Override
    public void complete(Flight flight) {
        throw new InvalidFlightStateException(getStateName(), "complete");
    }

    @Override
    public void delay(Flight flight) {
        throw new InvalidFlightStateException(getStateName(), "delay");
    }

    @Override
    public String getStateName() {
        return "DELAYED";
    }
}
