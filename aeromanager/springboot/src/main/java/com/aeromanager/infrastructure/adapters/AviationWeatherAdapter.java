package com.aeromanager.infrastructure.adapters;

import com.aeromanager.application.ports.out.WeatherServicePort;
import com.aeromanager.domain.valueobjects.WeatherCondition;
import com.aeromanager.domain.enums.WeatherSeverity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AviationWeatherAdapter implements WeatherServicePort {

    @Override
    public WeatherCondition getCurrentWeather(String airportCode) {
        // Simulation: returns normal weather
        return new WeatherCondition(
            WeatherSeverity.NORMAL,
            "Clear skies, visibility 10km",
            airportCode,
            LocalDateTime.now()
        );
    }
}
