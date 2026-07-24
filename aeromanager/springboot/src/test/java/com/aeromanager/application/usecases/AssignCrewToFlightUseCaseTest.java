package com.aeromanager.application.usecases;

import com.aeromanager.domain.entities.Aircraft;
import com.aeromanager.domain.entities.CrewMember;
import com.aeromanager.domain.entities.Flight;
import com.aeromanager.domain.enums.AircraftType;
import com.aeromanager.domain.enums.CrewRole;
import com.aeromanager.domain.valueobjects.Route;
import com.aeromanager.domain.rules.FlightDutyTimePolicy;
import com.aeromanager.domain.rules.CrewCompositionPolicy;
import com.aeromanager.domain.state.ScheduledState;
import com.aeromanager.application.ports.out.FlightRepository;
import com.aeromanager.application.ports.out.CrewMemberRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Optional;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AssignCrewToFlightUseCaseTest {

    @Mock
    private FlightRepository flightRepository;

    @Mock
    private CrewMemberRepository crewMemberRepository;

    @Mock
    private FlightDutyTimePolicy flightDutyTimePolicy; // Mock or real depending on preference, mocking here for simplicity or creating real if required by prompt

    // The prompt says "Create real FlightDutyTimePolicy and CrewCompositionPolicy"
    // So we will instantiate them manually instead of mocking.

    private AssignCrewToFlightUseCase useCase;

    @BeforeEach
    void setUp() {
        useCase = new AssignCrewToFlightUseCase(
                flightRepository,
                crewMemberRepository,
                new FlightDutyTimePolicy(),
                new CrewCompositionPolicy()
        );
    }

    @Test
    @DisplayName("should assign crew successfully")
    void shouldAssignCrewSuccessfully() {
        // Arrange
        Aircraft aircraft = new Aircraft(1L, "TC-JGV", AircraftType.A320);
        Flight flight = new Flight(
                1L, "TK1001", new Route("IST", "ESB", 450), aircraft,
                LocalDateTime.now(), LocalDateTime.now().plusHours(2),
                new ArrayList<>(), new ScheduledState()
        );
        CrewMember crew = new CrewMember(1L, "John", "Doe", CrewRole.CAPTAIN, new ArrayList<>(), Set.of(AircraftType.A320));

        when(flightRepository.findById(1L)).thenReturn(Optional.of(flight));
        when(crewMemberRepository.findById(1L)).thenReturn(Optional.of(crew));
        when(flightRepository.save(any(Flight.class))).thenReturn(flight);

        // Act
        Flight result = useCase.assignCrewToFlight(1L, 1L);

        // Assert
        assertThat(result.getAssignedCrew()).contains(crew);
    }

    @Test
    @DisplayName("should throw when crew not qualified")
    void shouldThrow_whenCrewNotQualified() {
        Aircraft aircraft = new Aircraft(1L, "TC-JGV", AircraftType.A330);
        Flight flight = new Flight(
                1L, "TK1001", new Route("IST", "ESB", 450), aircraft,
                LocalDateTime.now(), LocalDateTime.now().plusHours(2),
                new ArrayList<>(), new ScheduledState()
        );
        // Crew is qualified for A320, but flight is A330
        CrewMember crew = new CrewMember(1L, "John", "Doe", CrewRole.CAPTAIN, new ArrayList<>(), Set.of(AircraftType.A320));

        when(flightRepository.findById(1L)).thenReturn(Optional.of(flight));
        when(crewMemberRepository.findById(1L)).thenReturn(Optional.of(crew));

        assertThrows(RuntimeException.class, () -> useCase.assignCrewToFlight(1L, 1L));
    }

    @Test
    @DisplayName("should throw when flight not found")
    void shouldThrow_whenFlightNotFound() {
        when(flightRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> useCase.assignCrewToFlight(1L, 1L));
    }
}
