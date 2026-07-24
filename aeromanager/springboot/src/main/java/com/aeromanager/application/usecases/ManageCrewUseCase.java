package com.aeromanager.application.usecases;

import com.aeromanager.application.ports.in.ManageCrewPort;
import com.aeromanager.application.ports.out.CrewMemberRepository;
import com.aeromanager.domain.entities.CrewMember;
import com.aeromanager.domain.enums.AircraftType;
import com.aeromanager.domain.enums.CrewRole;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Slf4j
@Service
@RequiredArgsConstructor
public class ManageCrewUseCase implements ManageCrewPort {

    private final CrewMemberRepository crewMemberRepository;

    @Override
    public CrewMember createCrewMember(String firstName, String lastName, CrewRole role, Set<AircraftType> qualifiedTypes) {
        log.info("Creating crew member {} {}", firstName, lastName);
        CrewMember crewMember = CrewMember.builder()
                .firstName(firstName)
                .lastName(lastName)
                .role(role)
                .qualifiedAircraftTypes(qualifiedTypes)
                .build();
        return crewMemberRepository.save(crewMember);
    }

    @Override
    public CrewMember getCrewMemberById(Long id) {
        return crewMemberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Crew member not found with ID: " + id));
    }

    @Override
    public List<CrewMember> getAllCrewMembers() {
        return crewMemberRepository.findAll();
    }

    @Override
    public List<CrewMember> getCrewMembersByRole(CrewRole role) {
        return crewMemberRepository.findByRole(role);
    }

    @Override
    public void deleteCrewMember(Long id) {
        log.info("Deleting crew member {}", id);
        crewMemberRepository.deleteById(id);
    }
}
