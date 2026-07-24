package com.aeromanager.infrastructure.persistence.entities;

import com.aeromanager.domain.enums.AircraftType;
import com.aeromanager.domain.enums.CrewRole;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "crew_members")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CrewMemberJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CrewRole role;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "crew_qualified_types", joinColumns = @JoinColumn(name = "crew_member_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "aircraft_type")
    @Builder.Default
    private Set<AircraftType> qualifiedAircraftTypes = new HashSet<>();

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "crew_duty_periods", joinColumns = @JoinColumn(name = "crew_member_id"))
    @Builder.Default
    private List<DutyPeriodEmbeddable> dutyPeriods = new ArrayList<>();
}
