package com.aeromanager.domain.exceptions;

public class InvalidFlightStateException extends RuntimeException {
    public InvalidFlightStateException(String currentState, String attemptedAction) {
        super(String.format("Cannot perform action '%s' from state '%s'", attemptedAction, currentState));
    }
}
