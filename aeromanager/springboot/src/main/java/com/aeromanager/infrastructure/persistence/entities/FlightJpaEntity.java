package com.aeromanager.infrastructure.persistence.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "flights")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FlightJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String flightNumber;

    @Column(nullable = false)
    private String departureAirport;

    @Column(nullable = false)
    private String arrivalAirport;

    private int distanceKm;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "aircraft_id")
    private AircraftJpaEntity aircraft;

    private LocalDateTime scheduledDeparture;
    private LocalDateTime scheduledArrival;

    @Column(nullable = false)
    private String state; // Store state name as string

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "flight_crew",
            joinColumns = @JoinColumn(name = "flight_id"),
            inverseJoinColumns = @JoinColumn(name = "crew_member_id"))
    @Builder.Default
    private List<CrewMemberJpaEntity> assignedCrew = new ArrayList<>();
}
