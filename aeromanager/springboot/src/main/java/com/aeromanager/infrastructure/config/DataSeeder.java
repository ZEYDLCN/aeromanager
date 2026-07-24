package com.aeromanager.infrastructure.config;

import com.aeromanager.application.ports.out.AircraftRepository;
import com.aeromanager.application.ports.out.CrewMemberRepository;
import com.aeromanager.application.ports.out.FlightRepository;
import com.aeromanager.domain.entities.Aircraft;
import com.aeromanager.domain.entities.CrewMember;
import com.aeromanager.domain.entities.Flight;
import com.aeromanager.domain.valueobjects.Route;
import com.aeromanager.domain.enums.AircraftType;
import com.aeromanager.domain.enums.CrewRole;
import com.aeromanager.domain.state.ScheduledState;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Set;

@Component
@Order(1)
@Slf4j
public class DataSeeder implements CommandLineRunner {

    private final AircraftRepository aircraftRepository;
    private final CrewMemberRepository crewMemberRepository;
    private final FlightRepository flightRepository;

    public DataSeeder(AircraftRepository aircraftRepository,
                      CrewMemberRepository crewMemberRepository,
                      FlightRepository flightRepository) {
        this.aircraftRepository = aircraftRepository;
        this.crewMemberRepository = crewMemberRepository;
        this.flightRepository = flightRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        log.info("Starting data seeder...");

        Aircraft a1 = aircraftRepository.save(Aircraft.builder().registration("TC-AER").type(AircraftType.A320).build());
        Aircraft a2 = aircraftRepository.save(Aircraft.builder().registration("TC-SKY").type(AircraftType.B737).build());
        Aircraft a3 = aircraftRepository.save(Aircraft.builder().registration("TC-LNG").type(AircraftType.A330).build());
        Aircraft a4 = aircraftRepository.save(Aircraft.builder().registration("TC-WDE").type(AircraftType.B777).build());

        CrewMember c1 = crewMemberRepository.save(CrewMember.builder().firstName("Ahmet").lastName("Yılmaz").role(CrewRole.CAPTAIN).qualifiedAircraftTypes(Set.of(AircraftType.A320, AircraftType.B737)).dutyPeriods(new ArrayList<>()).build());
        CrewMember c2 = crewMemberRepository.save(CrewMember.builder().firstName("Elif").lastName("Demir").role(CrewRole.CAPTAIN).qualifiedAircraftTypes(Set.of(AircraftType.A330, AircraftType.B777)).dutyPeriods(new ArrayList<>()).build());
        CrewMember c3 = crewMemberRepository.save(CrewMember.builder().firstName("Mehmet").lastName("Kaya").role(CrewRole.FIRST_OFFICER).qualifiedAircraftTypes(Set.of(AircraftType.A320, AircraftType.B737)).dutyPeriods(new ArrayList<>()).build());
        CrewMember c4 = crewMemberRepository.save(CrewMember.builder().firstName("Zeynep").lastName("Öztürk").role(CrewRole.FIRST_OFFICER).qualifiedAircraftTypes(Set.of(AircraftType.A330, AircraftType.B777)).dutyPeriods(new ArrayList<>()).build());
        CrewMember c5 = crewMemberRepository.save(CrewMember.builder().firstName("Ayşe").lastName("Çelik").role(CrewRole.CABIN_CHIEF).qualifiedAircraftTypes(Set.of(AircraftType.A320, AircraftType.B737, AircraftType.A330, AircraftType.B777)).dutyPeriods(new ArrayList<>()).build());
        CrewMember c6 = crewMemberRepository.save(CrewMember.builder().firstName("Ali").lastName("Yıldız").role(CrewRole.CABIN_CREW).qualifiedAircraftTypes(Set.of(AircraftType.A320, AircraftType.B737, AircraftType.A330, AircraftType.B777)).dutyPeriods(new ArrayList<>()).build());
        CrewMember c7 = crewMemberRepository.save(CrewMember.builder().firstName("Can").lastName("Arslan").role(CrewRole.CABIN_CREW).qualifiedAircraftTypes(Set.of(AircraftType.A320, AircraftType.B737, AircraftType.A330, AircraftType.B777)).dutyPeriods(new ArrayList<>()).build());
        CrewMember c8 = crewMemberRepository.save(CrewMember.builder().firstName("Deniz").lastName("Koç").role(CrewRole.CABIN_CREW).qualifiedAircraftTypes(Set.of(AircraftType.A320, AircraftType.B737, AircraftType.A330, AircraftType.B777)).dutyPeriods(new ArrayList<>()).build());
        CrewMember c9 = crewMemberRepository.save(CrewMember.builder().firstName("Selin").lastName("Aydın").role(CrewRole.CABIN_CREW).qualifiedAircraftTypes(Set.of(AircraftType.A320, AircraftType.B737, AircraftType.A330, AircraftType.B777)).dutyPeriods(new ArrayList<>()).build());

        LocalDateTime now = LocalDateTime.now();

        flightRepository.save(Flight.builder()
                .flightNumber("TK2001")
                .route(new Route("IST", "ESB", 450))
                .aircraft(a1)
                .scheduledDeparture(now.plusDays(1).withHour(8).withMinute(0).withSecond(0).withNano(0))
                .scheduledArrival(now.plusDays(1).withHour(9).withMinute(15).withSecond(0).withNano(0))
                .state(new ScheduledState())
                .assignedCrew(new ArrayList<>())
                .build());

        flightRepository.save(Flight.builder()
                .flightNumber("TK2045")
                .route(new Route("IST", "AYT", 500))
                .aircraft(a2)
                .scheduledDeparture(now.plusDays(1).withHour(10).withMinute(30).withSecond(0).withNano(0))
                .scheduledArrival(now.plusDays(1).withHour(11).withMinute(45).withSecond(0).withNano(0))
                .state(new ScheduledState())
                .assignedCrew(new ArrayList<>())
                .build());

        flightRepository.save(Flight.builder()
                .flightNumber("TK0012")
                .route(new Route("IST", "JFK", 8500))
                .aircraft(a4)
                .scheduledDeparture(now.plusDays(2).withHour(22).withMinute(0).withSecond(0).withNano(0))
                .scheduledArrival(now.plusDays(3).withHour(5).withMinute(0).withSecond(0).withNano(0))
                .state(new ScheduledState())
                .assignedCrew(new ArrayList<>())
                .build());

        log.info("Data seeding completed.");
    }
}
