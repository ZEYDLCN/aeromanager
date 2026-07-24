package com.aeromanager.domain.state;

import com.aeromanager.domain.exceptions.InvalidFlightStateException;
import com.aeromanager.domain.entities.Aircraft;
import com.aeromanager.domain.entities.Flight;
import com.aeromanager.domain.enums.AircraftType;
import com.aeromanager.domain.valueobjects.Route;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FlightStateTest {

    private Flight flight;

    @BeforeEach
    void setUp() {
        Aircraft aircraft = new Aircraft(1L, "TC-JGV", AircraftType.A320);
        Route route = new Route("IST", "ESB", 450);
        flight = Flight.builder()
                .id(1L)
                .flightNumber("TK1001")
                .route(route)
                .aircraft(aircraft)
                .scheduledDeparture(LocalDateTime.now().plusHours(1))
                .scheduledArrival(LocalDateTime.now().plusHours(2))
                .assignedCrew(new ArrayList<>())
                .state(new ScheduledState())
                .build();
    }

    @Test
    @DisplayName("should board successfully from SCHEDULED")
    void scheduled_board_success() {
        flight.board();
        assertThat(flight.getStateName()).isEqualTo("BOARDING");
    }

    @Test
    @DisplayName("should delay successfully from SCHEDULED")
    void scheduled_delay_success() {
        flight.delay();
        assertThat(flight.getStateName()).isEqualTo("DELAYED");
    }

    @Test
    @DisplayName("should fail takeoff from SCHEDULED")
    void scheduled_takeoff_fails() {
        assertThrows(InvalidFlightStateException.class, () -> flight.takeoff());
    }

    @Test
    @DisplayName("should fail complete from SCHEDULED")
    void scheduled_complete_fails() {
        assertThrows(InvalidFlightStateException.class, () -> flight.complete());
    }

    @Test
    @DisplayName("should takeoff successfully from BOARDING")
    void boarding_takeoff_success() {
        flight.board();
        flight.takeoff();
        assertThat(flight.getStateName()).isEqualTo("AIRBORNE");
    }

    @Test
    @DisplayName("should delay successfully from BOARDING")
    void boarding_delay_success() {
        flight.board();
        flight.delay();
        assertThat(flight.getStateName()).isEqualTo("DELAYED");
    }

    @Test
    @DisplayName("should fail board from BOARDING")
    void boarding_board_fails() {
        flight.board();
        assertThrows(InvalidFlightStateException.class, () -> flight.board());
    }

    @Test
    @DisplayName("should board successfully from DELAYED")
    void delayed_board_success() {
        flight.delay();
        flight.board();
        assertThat(flight.getStateName()).isEqualTo("BOARDING");
    }

    @Test
    @DisplayName("should complete successfully from AIRBORNE")
    void airborne_complete_success() {
        flight.board();
        flight.takeoff();
        flight.complete();
        assertThat(flight.getStateName()).isEqualTo("COMPLETED");
    }

    @Test
    @DisplayName("should fail board from AIRBORNE")
    void airborne_board_fails() {
        flight.board();
        flight.takeoff();
        assertThrows(InvalidFlightStateException.class, () -> flight.board());
    }

    @Test
    @DisplayName("should fail delay from AIRBORNE")
    void airborne_delay_fails() {
        flight.board();
        flight.takeoff();
        assertThrows(InvalidFlightStateException.class, () -> flight.delay());
    }

    @Test
    @DisplayName("should fail board from COMPLETED")
    void completed_board_fails() {
        flight.board();
        flight.takeoff();
        flight.complete();
        assertThrows(InvalidFlightStateException.class, () -> flight.board());
    }

    @Test
    @DisplayName("should fail takeoff from COMPLETED")
    void completed_takeoff_fails() {
        flight.board();
        flight.takeoff();
        flight.complete();
        assertThrows(InvalidFlightStateException.class, () -> flight.takeoff());
    }

    @Test
    @DisplayName("should fail delay from COMPLETED")
    void completed_delay_fails() {
        flight.board();
        flight.takeoff();
        flight.complete();
        assertThrows(InvalidFlightStateException.class, () -> flight.delay());
    }

    @Test
    @DisplayName("should fail complete from COMPLETED")
    void completed_complete_fails() {
        flight.board();
        flight.takeoff();
        flight.complete();
        assertThrows(InvalidFlightStateException.class, () -> flight.complete());
    }
}
