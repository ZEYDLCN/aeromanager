package com.aeromanager.domain.entities;

import com.aeromanager.domain.state.FlightState;
import com.aeromanager.domain.state.ScheduledState;
import com.aeromanager.domain.valueobjects.Route;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.EqualsAndHashCode;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@ToString
public class Flight {
    private Long id;
    private String flightNumber;
    private Route route;
    private Aircraft aircraft;
    private LocalDateTime scheduledDeparture;
    private LocalDateTime scheduledArrival;
    
    @Builder.Default
    private List<CrewMember> assignedCrew = new ArrayList<>();
    
    @Builder.Default
    private FlightState state = new ScheduledState();

    public void board() {
        state.board(this);
    }

    public void takeoff() {
        state.takeoff(this);
    }

    public void complete() {
        state.complete(this);
    }

    public void delay() {
        state.delay(this);
    }

    public String getStateName() {
        return state.getStateName();
    }

    public void assignCrew(CrewMember member) {
        if (assignedCrew == null) {
            assignedCrew = new ArrayList<>();
        }
        assignedCrew.add(member);
    }

    public double getFlightDurationHours() {
        if (scheduledDeparture == null || scheduledArrival == null) {
            return 0.0;
        }
        return Duration.between(scheduledDeparture, scheduledArrival).toMinutes() / 60.0;
    }
}
