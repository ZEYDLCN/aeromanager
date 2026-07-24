package com.aeromanager.application.observers;

import com.aeromanager.application.ports.out.FlightRepository;
import com.aeromanager.domain.valueobjects.WeatherCondition;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Slf4j
@Component
@RequiredArgsConstructor
public class WeatherAlertMonitor {
    private final List<WeatherAlertObserver> observers = new CopyOnWriteArrayList<>();
    private final FlightRepository flightRepository;

    public void registerObserver(WeatherAlertObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(WeatherAlertObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers(WeatherCondition condition) {
        for (WeatherAlertObserver observer : observers) {
            observer.onWeatherAlert(condition);
        }
    }

    public void processWeatherUpdate(WeatherCondition condition) {
        log.info("Processing weather update for airport: {}", condition.affectedAirport());
        notifyObservers(condition);
    }
}
