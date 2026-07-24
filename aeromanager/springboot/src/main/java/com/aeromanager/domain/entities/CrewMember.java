package com.aeromanager.domain.entities;

import com.aeromanager.domain.enums.AircraftType;
import com.aeromanager.domain.enums.CrewRole;
import com.aeromanager.domain.valueobjects.DutyPeriod;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@ToString
public class CrewMember {
    private Long id;
    private String firstName;
    private String lastName;
    private CrewRole role;
    
    @Builder.Default
    private List<DutyPeriod> dutyPeriods = new ArrayList<>();
    
    @Builder.Default
    private Set<AircraftType> qualifiedAircraftTypes = new HashSet<>();

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public void addDutyPeriod(DutyPeriod dutyPeriod) {
        if (dutyPeriods == null) {
            dutyPeriods = new ArrayList<>();
        }
        dutyPeriods.add(dutyPeriod);
    }

    public double getTotalFlightHoursInPeriod(int days) {
        if (dutyPeriods == null) return 0.0;
        
        LocalDateTime cutoff = LocalDateTime.now().minusDays(days);
        return dutyPeriods.stream()
                .filter(dp -> dp.startTime().isAfter(cutoff) || dp.startTime().isEqual(cutoff))
                .mapToDouble(DutyPeriod::flightHours)
                .sum();
    }

    public boolean isQualifiedFor(AircraftType type) {
        return qualifiedAircraftTypes != null && qualifiedAircraftTypes.contains(type);
    }
}
