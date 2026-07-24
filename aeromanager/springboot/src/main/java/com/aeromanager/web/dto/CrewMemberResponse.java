package com.aeromanager.web.dto;

import com.aeromanager.domain.entities.CrewMember;
import java.util.Set;
import java.util.stream.Collectors;

public record CrewMemberResponse(
        Long id,
        String firstName,
        String lastName,
        String role,
        Set<String> qualifiedAircraftTypes,
        double totalFlightHours7Days,
        double totalFlightHours28Days
) {
    public static CrewMemberResponse fromDomain(CrewMember member) {
        return new CrewMemberResponse(
                member.getId(),
                member.getFirstName(),
                member.getLastName(),
                member.getRole() != null ? member.getRole().name() : null,
                member.getQualifiedAircraftTypes() != null ? 
                        member.getQualifiedAircraftTypes().stream()
                              .map(Enum::name)
                              .collect(Collectors.toSet()) : Set.of(),
                member.getTotalFlightHoursInPeriod(7),
                member.getTotalFlightHoursInPeriod(28)
        );
    }
}
