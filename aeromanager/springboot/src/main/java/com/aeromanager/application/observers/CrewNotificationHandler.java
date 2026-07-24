package com.aeromanager.application.observers;

import com.aeromanager.application.ports.out.FlightRepository;
import com.aeromanager.domain.entities.Flight;
import com.aeromanager.domain.valueobjects.WeatherCondition;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class CrewNotificationHandler implements WeatherAlertObserver {

    private final FlightRepository flightRepository;

    @Override
    public void onWeatherAlert(WeatherCondition condition) {
        log.info("Notifying crews about weather condition at {}: {}", condition.affectedAirport(), condition.description());
        List<Flight> affectedFlights = flightRepository.findByRouteContainingAirport(condition.affectedAirport());
        for (Flight flight : affectedFlights) {
            flight.getAssignedCrew().forEach(crew -> {
                log.info("Notifying crew member {} {} about weather on flight {}", 
                    crew.getFirstName(), crew.getLastName(), flight.getFlightNumber());
            });
        }
    }
}
