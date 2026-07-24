package com.aeromanager.infrastructure.persistence.repositories;

import com.aeromanager.domain.enums.CrewRole;
import com.aeromanager.infrastructure.persistence.entities.CrewMemberJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CrewMemberJpaRepository extends JpaRepository<CrewMemberJpaEntity, Long> {
    List<CrewMemberJpaEntity> findByRole(CrewRole role);
}
