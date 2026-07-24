package com.aeromanager.application.ports.in;

import com.aeromanager.domain.entities.CrewMember;
import com.aeromanager.domain.enums.AircraftType;
import com.aeromanager.domain.enums.CrewRole;
import java.util.List;
import java.util.Set;

public interface ManageCrewPort {
    CrewMember createCrewMember(String firstName, String lastName, CrewRole role, Set<AircraftType> qualifiedTypes);
    CrewMember getCrewMemberById(Long id);
    List<CrewMember> getAllCrewMembers();
    List<CrewMember> getCrewMembersByRole(CrewRole role);
    void deleteCrewMember(Long id);
}
