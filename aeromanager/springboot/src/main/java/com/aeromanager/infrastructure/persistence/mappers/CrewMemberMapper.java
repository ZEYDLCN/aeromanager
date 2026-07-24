package com.aeromanager.infrastructure.persistence.mappers;

import com.aeromanager.domain.entities.CrewMember;
import com.aeromanager.domain.valueobjects.DutyPeriod;
import com.aeromanager.infrastructure.persistence.entities.CrewMemberJpaEntity;
import com.aeromanager.infrastructure.persistence.entities.DutyPeriodEmbeddable;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class CrewMemberMapper {
    public CrewMember toDomain(CrewMemberJpaEntity entity) {
        if (entity == null) return null;
        return CrewMember.builder()
                .id(entity.getId())
                .firstName(entity.getFirstName())
                .lastName(entity.getLastName())
                .role(entity.getRole())
                .qualifiedAircraftTypes(entity.getQualifiedAircraftTypes())
                .dutyPeriods(entity.getDutyPeriods().stream()
                        .map(dp -> new DutyPeriod(dp.getStartTime(), dp.getEndTime(), dp.getFlightHours()))
                        .collect(Collectors.toList()))
                .build();
    }

    public CrewMemberJpaEntity toEntity(CrewMember domain) {
        if (domain == null) return null;
        return CrewMemberJpaEntity.builder()
                .id(domain.getId())
                .firstName(domain.getFirstName())
                .lastName(domain.getLastName())
                .role(domain.getRole())
                .qualifiedAircraftTypes(domain.getQualifiedAircraftTypes())
                .dutyPeriods(domain.getDutyPeriods().stream()
                        .map(dp -> DutyPeriodEmbeddable.builder()
                                .startTime(dp.startTime())
                                .endTime(dp.endTime())
                                .flightHours(dp.flightHours())
                                .build())
                        .collect(Collectors.toList()))
                .build();
    }
}
