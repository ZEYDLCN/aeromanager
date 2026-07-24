package com.aeromanager.domain.exceptions;

public class FlightHourLimitExceededException extends RuntimeException {
    public FlightHourLimitExceededException(String crewMemberName, double currentHours, double maxHours, int periodDays) {
        super(String.format("Crew member %s has exceeded the flight hour limit. Current: %.2f hours, Limit: %.2f hours for period of %d days.",
                crewMemberName, currentHours, maxHours, periodDays));
    }
}
