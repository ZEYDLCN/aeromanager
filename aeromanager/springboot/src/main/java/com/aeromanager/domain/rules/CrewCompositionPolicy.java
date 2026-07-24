package com.aeromanager.domain.rules;

import com.aeromanager.domain.entities.CrewMember;
import com.aeromanager.domain.entities.Flight;
import com.aeromanager.domain.enums.CrewRole;
import com.aeromanager.domain.exceptions.InvalidCrewCompositionException;

import java.util.List;

public class CrewCompositionPolicy {
    public void validate(Flight flight) {
        List<CrewMember> crew = flight.getAssignedCrew();
        
        long captains = crew.stream().filter(c -> c.getRole() == CrewRole.CAPTAIN).count();
        long firstOfficers = crew.stream().filter(c -> c.getRole() == CrewRole.FIRST_OFFICER).count();
        long cabinChiefs = crew.stream().filter(c -> c.getRole() == CrewRole.CABIN_CHIEF).count();
        long cabinCrew = crew.stream().filter(c -> c.getRole() == CrewRole.CABIN_CREW).count();

        if (captains < 1) {
            throw new InvalidCrewCompositionException("At least 1 CAPTAIN is required for the flight.");
        }
        
        if (firstOfficers < 1) {
            throw new InvalidCrewCompositionException("At least 1 FIRST_OFFICER is required for the flight.");
        }

        int requiredCabinCrew = flight.getAircraft() != null ? flight.getAircraft().getRequiredCabinCrew() : 0;
        
        if ((cabinCrew + cabinChiefs) < requiredCabinCrew) {
            throw new InvalidCrewCompositionException(
                    String.format("Not enough cabin crew members. Required: %d, Assigned: %d", 
                    requiredCabinCrew, cabinCrew + cabinChiefs)
            );
        }

        if ((cabinCrew + cabinChiefs) > 0 && cabinChiefs < 1) {
            throw new InvalidCrewCompositionException("At least 1 CABIN_CHIEF is required when there are cabin crew members.");
        }
    }
}
