package com.aeromanager.application.usecases;

import com.aeromanager.application.observers.WeatherAlertMonitor;
import com.aeromanager.application.ports.in.ProcessWeatherAlertPort;
import com.aeromanager.domain.valueobjects.WeatherCondition;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProcessMeteorologicalAlertUseCase implements ProcessWeatherAlertPort {

    private final WeatherAlertMonitor weatherAlertMonitor;

    @Override
    public void processAlert(WeatherCondition condition) {
        log.info("Processing meteorological alert for {}", condition.affectedAirport());
        weatherAlertMonitor.processWeatherUpdate(condition);
    }
}
