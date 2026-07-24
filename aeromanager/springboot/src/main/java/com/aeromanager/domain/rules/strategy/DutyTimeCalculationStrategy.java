package com.aeromanager.domain.rules.strategy;

public interface DutyTimeCalculationStrategy {
    double getMaxDailyDutyHours();
    double getMaxWeeklyFlightHours();
    double getMaxMonthlyFlightHours();
    double getMinRestPeriodHours();
}
