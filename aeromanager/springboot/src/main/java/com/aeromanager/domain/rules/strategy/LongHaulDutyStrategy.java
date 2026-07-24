package com.aeromanager.domain.rules.strategy;

public class LongHaulDutyStrategy implements DutyTimeCalculationStrategy {
    @Override
    public double getMaxDailyDutyHours() {
        return 16.0;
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
        return 14.0;
    }
}
