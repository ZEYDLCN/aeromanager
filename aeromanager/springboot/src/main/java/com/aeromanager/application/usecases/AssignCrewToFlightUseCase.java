package com.aeromanager.application.usecases;

import com.aeromanager.application.ports.in.AssignCrewPort;
import com.aeromanager.application.ports.out.CrewMemberRepository;
import com.aeromanager.application.ports.out.FlightRepository;
import com.aeromanager.domain.entities.CrewMember;
import com.aeromanager.domain.entities.Flight;
import com.aeromanager.domain.rules.CrewCompositionPolicy;
import com.aeromanager.domain.rules.FlightDutyTimePolicy;
import com.aeromanager.domain.rules.strategy.DutyTimeCalculationStrategy;
import com.aeromanager.domain.rules.strategy.LongHaulDutyStrategy;
import com.aeromanager.domain.rules.strategy.ShortHaulDutyStrategy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class AssignCrewToFlightUseCase implements AssignCrewPort {

    private final FlightRepository flightRepository;
    private final CrewMemberRepository crewMemberRepository;
    private final FlightDutyTimePolicy flightDutyTimePolicy;
    private final CrewCompositionPolicy crewCompositionPolicy;

    @Override
    public Flight assignCrewToFlight(Long flightId, Long crewMemberId) {
        log.info("Assigning crew member {} to flight {}", crewMemberId, flightId);
        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() -> new RuntimeException("Flight not found with ID: " + flightId));
        CrewMember crewMember = crewMemberRepository.findById(crewMemberId)
                .orElseThrow(() -> new RuntimeException("Crew member not found with ID: " + crewMemberId));

        DutyTimeCalculationStrategy strategy = flight.getRoute().isShortHaul() ? 
                new ShortHaulDutyStrategy() : new LongHaulDutyStrategy();

        flightDutyTimePolicy.validate(crewMember, flight, strategy);

        if (!crewMember.isQualifiedFor(flight.getAircraft().getType())) {
            throw new RuntimeException("Crew member is not qualified for aircraft type: " + flight.getAircraft().getType());
        }

        flight.assignCrew(crewMember);
        // Note: we might want to run crewCompositionPolicy.validate(flight) if needed, 
        // but typically that's done when the crew is fully formed.
        
        return flightRepository.save(flight);
    }
}
