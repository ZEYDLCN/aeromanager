package com.aeromanager.application.ports.out;

import com.aeromanager.domain.entities.CrewMember;
import com.aeromanager.domain.enums.CrewRole;
import java.util.List;
import java.util.Optional;

public interface CrewMemberRepository {
    CrewMember save(CrewMember crewMember);
    Optional<CrewMember> findById(Long id);
    List<CrewMember> findAll();
    List<CrewMember> findByRole(CrewRole role);
    void deleteById(Long id);
}
