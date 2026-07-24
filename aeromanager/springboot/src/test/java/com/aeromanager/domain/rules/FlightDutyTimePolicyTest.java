package com.aeromanager.domain.rules;

import com.aeromanager.domain.exceptions.FlightHourLimitExceededException;
import com.aeromanager.domain.entities.Aircraft;
import com.aeromanager.domain.entities.CrewMember;
import com.aeromanager.domain.entities.Flight;
import com.aeromanager.domain.enums.AircraftType;
import com.aeromanager.domain.enums.CrewRole;
import com.aeromanager.domain.valueobjects.DutyPeriod;
import com.aeromanager.domain.valueobjects.Route;
import com.aeromanager.domain.rules.strategy.DutyTimeCalculationStrategy;
import com.aeromanager.domain.rules.strategy.ShortHaulDutyStrategy;
import com.aeromanager.domain.state.ScheduledState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FlightDutyTimePolicyTest {

    private FlightDutyTimePolicy policy;
    private DutyTimeCalculationStrategy strategy;
    private Flight shortFlight;

    @BeforeEach
    void setUp() {
        policy = new FlightDutyTimePolicy();
        strategy = new ShortHaulDutyStrategy();
        
        Aircraft aircraft = new Aircraft(1L, "TC-JGV", AircraftType.A320);
        Route route = new Route("IST", "ESB", 450);
        shortFlight = new Flight(
                1L,
                "TK1001",
                route,
                aircraft,
                LocalDateTime.now(),
                LocalDateTime.now().plusHours(2), // 2-hour flight
                new ArrayList<>(),
                new ScheduledState()
        );
    }

    @Test
    @DisplayName("should pass when crew has no existing duty periods")
    void shouldPass_whenCrewHasNoExistingDutyPeriods() {
        CrewMember crew = new CrewMember(1L, "John", "Doe", CrewRole.CAPTAIN, new ArrayList<>(), Set.of(AircraftType.A320));
        
        // This shouldn't throw an exception
        policy.validate(crew, shortFlight, strategy);
    }

    @Test
    @DisplayName("should fail when weekly limit exceeded")
    void shouldFail_whenWeeklyLimitExceeded() {
        CrewMember crew = new CrewMember(1L, "Jane", "Smith", CrewRole.CAPTAIN, new ArrayList<>(), Set.of(AircraftType.A320));
        
        // Add 29 hours in the last 7 days
        LocalDateTime now = LocalDateTime.now();
        crew.addDutyPeriod(new DutyPeriod(now.minusDays(2), now.minusDays(2).plusHours(29), 29.0));
        
        // Adding a 2-hour flight will exceed the 30-hour weekly limit
        assertThrows(FlightHourLimitExceededException.class, () -> policy.validate(crew, shortFlight, strategy));
    }

    @Test
    @DisplayName("should fail when monthly limit exceeded")
    void shouldFail_whenMonthlyLimitExceeded() {
        CrewMember crew = new CrewMember(1L, "Alice", "Brown", CrewRole.CAPTAIN, new ArrayList<>(), Set.of(AircraftType.A320));
        
        // Add 99 hours in the last 28 days
        LocalDateTime now = LocalDateTime.now();
        crew.addDutyPeriod(new DutyPeriod(now.minusDays(15), now.minusDays(15).plusHours(99), 99.0));
        
        // Adding a 2-hour flight will exceed the 100-hour monthly limit
        assertThrows(FlightHourLimitExceededException.class, () -> policy.validate(crew, shortFlight, strategy));
    }

    @Test
    @DisplayName("should pass when exactly at limit")
    void shouldPass_whenExactlyAtLimit() {
        CrewMember crew = new CrewMember(1L, "Bob", "White", CrewRole.CAPTAIN, new ArrayList<>(), Set.of(AircraftType.A320));
        
        // Add 28 hours in the last 7 days
        LocalDateTime now = LocalDateTime.now();
        crew.addDutyPeriod(new DutyPeriod(now.minusDays(2), now.minusDays(2).plusHours(28), 28.0));
        
        // Adding a 2-hour flight will total 30 hours, exactly the limit
        policy.validate(crew, shortFlight, strategy);
    }
}
