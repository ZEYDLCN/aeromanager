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
public class FlightStatusManager implements WeatherAlertObserver {

    private final FlightRepository flightRepository;

    @Override
    public void onWeatherAlert(WeatherCondition condition) {
        if (condition.isDangerous()) {
            log.warn("Dangerous weather condition detected at {}. Delaying affected flights.", condition.affectedAirport());
            List<Flight> affectedFlights = flightRepository.findByRouteContainingAirport(condition.affectedAirport());
            for (Flight flight : affectedFlights) {
                try {
                    flight.delay();
                    flightRepository.save(flight);
                    log.info("Flight {} has been delayed due to weather.", flight.getFlightNumber());
                } catch (Exception e) {
                    log.error("Failed to delay flight {}: {}", flight.getFlightNumber(), e.getMessage());
                }
            }
        }
    }
}
