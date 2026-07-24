package com.aeromanager.domain.rules;

import com.aeromanager.domain.exceptions.InvalidCrewCompositionException;
import com.aeromanager.domain.entities.Aircraft;
import com.aeromanager.domain.entities.CrewMember;
import com.aeromanager.domain.entities.Flight;
import com.aeromanager.domain.enums.AircraftType;
import com.aeromanager.domain.enums.CrewRole;
import com.aeromanager.domain.valueobjects.Route;
import com.aeromanager.domain.state.ScheduledState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertThrows;

class CrewCompositionPolicyTest {

    private CrewCompositionPolicy policy;
    private Flight flight;
    private Aircraft aircraft;

    @BeforeEach
    void setUp() {
        policy = new CrewCompositionPolicy();
        
        aircraft = new Aircraft(1L, "TC-JGV", AircraftType.A320); // requires 4 cabin crew
        Route route = new Route("IST", "ESB", 450);
        flight = new Flight(
                1L,
                "TK1001",
                route,
                aircraft,
                LocalDateTime.now(),
                LocalDateTime.now().plusHours(2),
                new ArrayList<>(),
                new ScheduledState()
        );
    }

    @Test
    @DisplayName("should fail when no captain")
    void shouldFail_whenNoCaptain() {
        flight.assignCrew(new CrewMember(2L, "Jane", "Doe", CrewRole.FIRST_OFFICER, new ArrayList<>(), Set.of(AircraftType.A320)));
        flight.assignCrew(new CrewMember(3L, "Alice", "Smith", CrewRole.CABIN_CHIEF, new ArrayList<>(), Set.of(AircraftType.A320)));
        flight.assignCrew(new CrewMember(4L, "Bob", "Brown", CrewRole.CABIN_CREW, new ArrayList<>(), Set.of(AircraftType.A320)));
        flight.assignCrew(new CrewMember(5L, "Charlie", "Davis", CrewRole.CABIN_CREW, new ArrayList<>(), Set.of(AircraftType.A320)));
        flight.assignCrew(new CrewMember(6L, "Dave", "Evans", CrewRole.CABIN_CREW, new ArrayList<>(), Set.of(AircraftType.A320)));
        
        assertThrows(InvalidCrewCompositionException.class, () -> policy.validate(flight));
    }

    @Test
    @DisplayName("should fail when no first officer")
    void shouldFail_whenNoFirstOfficer() {
        flight.assignCrew(new CrewMember(1L, "John", "Doe", CrewRole.CAPTAIN, new ArrayList<>(), Set.of(AircraftType.A320)));
        flight.assignCrew(new CrewMember(3L, "Alice", "Smith", CrewRole.CABIN_CHIEF, new ArrayList<>(), Set.of(AircraftType.A320)));
        flight.assignCrew(new CrewMember(4L, "Bob", "Brown", CrewRole.CABIN_CREW, new ArrayList<>(), Set.of(AircraftType.A320)));
        flight.assignCrew(new CrewMember(5L, "Charlie", "Davis", CrewRole.CABIN_CREW, new ArrayList<>(), Set.of(AircraftType.A320)));
        flight.assignCrew(new CrewMember(6L, "Dave", "Evans", CrewRole.CABIN_CREW, new ArrayList<>(), Set.of(AircraftType.A320)));
        
        assertThrows(InvalidCrewCompositionException.class, () -> policy.validate(flight));
    }

    @Test
    @DisplayName("should fail when insufficient cabin crew")
    void shouldFail_whenInsufficientCabinCrew() {
        flight.assignCrew(new CrewMember(1L, "John", "Doe", CrewRole.CAPTAIN, new ArrayList<>(), Set.of(AircraftType.A320)));
        flight.assignCrew(new CrewMember(2L, "Jane", "Doe", CrewRole.FIRST_OFFICER, new ArrayList<>(), Set.of(AircraftType.A320)));
        flight.assignCrew(new CrewMember(3L, "Alice", "Smith", CrewRole.CABIN_CHIEF, new ArrayList<>(), Set.of(AircraftType.A320)));
        flight.assignCrew(new CrewMember(4L, "Bob", "Brown", CrewRole.CABIN_CREW, new ArrayList<>(), Set.of(AircraftType.A320)));
        // Only 2 cabin crew (including chief), A320 requires 4
        
        assertThrows(InvalidCrewCompositionException.class, () -> policy.validate(flight));
    }

    @Test
    @DisplayName("should pass when valid composition")
    void shouldPass_whenValidComposition() {
        flight.assignCrew(new CrewMember(1L, "John", "Doe", CrewRole.CAPTAIN, new ArrayList<>(), Set.of(AircraftType.A320)));
        flight.assignCrew(new CrewMember(2L, "Jane", "Doe", CrewRole.FIRST_OFFICER, new ArrayList<>(), Set.of(AircraftType.A320)));
        flight.assignCrew(new CrewMember(3L, "Alice", "Smith", CrewRole.CABIN_CHIEF, new ArrayList<>(), Set.of(AircraftType.A320)));
        flight.assignCrew(new CrewMember(4L, "Bob", "Brown", CrewRole.CABIN_CREW, new ArrayList<>(), Set.of(AircraftType.A320)));
        flight.assignCrew(new CrewMember(5L, "Charlie", "Davis", CrewRole.CABIN_CREW, new ArrayList<>(), Set.of(AircraftType.A320)));
        flight.assignCrew(new CrewMember(6L, "Dave", "Evans", CrewRole.CABIN_CREW, new ArrayList<>(), Set.of(AircraftType.A320)));
        
        // Should not throw
        policy.validate(flight);
    }
}
