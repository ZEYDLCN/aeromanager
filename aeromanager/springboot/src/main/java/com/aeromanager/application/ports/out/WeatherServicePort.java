package com.aeromanager.application.ports.out;

import com.aeromanager.domain.valueobjects.WeatherCondition;

public interface WeatherServicePort {
    WeatherCondition getCurrentWeather(String airportCode);
}
