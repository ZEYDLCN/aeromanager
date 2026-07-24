package com.aeromanager.domain.rules.strategy;

public class ShortHaulDutyStrategy implements DutyTimeCalculationStrategy {
    @Override
    public double getMaxDailyDutyHours() {
        return 13.0;
    }

    @Override
    public double getMaxWeeklyFlightHours() {
        return 30.0;
    }

    @Override
    public double getMaxMonthlyFlightHours() {
        return 100.0;
    }

    @Override
    public double getMinRestPeriodHours() {
        return 10.0;
    }
}
