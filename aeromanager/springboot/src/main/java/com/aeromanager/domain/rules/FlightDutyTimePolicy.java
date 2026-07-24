package com.aeromanager.domain.rules;

import com.aeromanager.domain.entities.CrewMember;
import com.aeromanager.domain.entities.Flight;
import com.aeromanager.domain.exceptions.FlightHourLimitExceededException;
import com.aeromanager.domain.rules.strategy.DutyTimeCalculationStrategy;

public class FlightDutyTimePolicy {
    public void validate(CrewMember crew, Flight flight, DutyTimeCalculationStrategy strategy) {
        double weeklyHours = crew.getTotalFlightHoursInPeriod(7);
        double monthlyHours = crew.getTotalFlightHoursInPeriod(28);
        double flightDuration = flight.getFlightDurationHours();

        if (weeklyHours + flightDuration > strategy.getMaxWeeklyFlightHours()) {
            throw new FlightHourLimitExceededException(
                    crew.getFullName(),
                    weeklyHours + flightDuration,
                    strategy.getMaxWeeklyFlightHours(),
                    7
            );
        }

        if (monthlyHours + flightDuration > strategy.getMaxMonthlyFlightHours()) {
            throw new FlightHourLimitExceededException(
                    crew.getFullName(),
                    monthlyHours + flightDuration,
                    strategy.getMaxMonthlyFlightHours(),
                    28
            );
        }
    }
}
