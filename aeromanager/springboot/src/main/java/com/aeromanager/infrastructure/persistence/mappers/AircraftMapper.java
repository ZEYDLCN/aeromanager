package com.aeromanager.infrastructure.persistence.mappers;

import com.aeromanager.domain.entities.Aircraft;
import com.aeromanager.infrastructure.persistence.entities.AircraftJpaEntity;
import org.springframework.stereotype.Component;

@Component
public class AircraftMapper {
    public Aircraft toDomain(AircraftJpaEntity entity) {
        if (entity == null) return null;
        return Aircraft.builder()
                .id(entity.getId())
                .registration(entity.getRegistration())
                .type(entity.getType())
                .build();
    }

    public AircraftJpaEntity toEntity(Aircraft domain) {
        if (domain == null) return null;
        return AircraftJpaEntity.builder()
                .id(domain.getId())
                .registration(domain.getRegistration())
                .type(domain.getType())
                .build();
    }
}
