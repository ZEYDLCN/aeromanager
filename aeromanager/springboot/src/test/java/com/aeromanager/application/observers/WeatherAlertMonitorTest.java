package com.aeromanager.application.observers;

import com.aeromanager.domain.valueobjects.WeatherCondition;
import com.aeromanager.domain.enums.WeatherSeverity;
import com.aeromanager.application.ports.out.FlightRepository;
import org.mockito.Mock;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.mockito.Mockito.*;

class WeatherAlertMonitorTest {

    @Mock FlightRepository flightRepository;
    private WeatherAlertMonitor monitor;
    private WeatherAlertObserver observer1;
    private WeatherAlertObserver observer2;

    @BeforeEach
    void setUp() {
        flightRepository = mock(FlightRepository.class);
        monitor = new WeatherAlertMonitor(flightRepository);
        observer1 = mock(WeatherAlertObserver.class);
        observer2 = mock(WeatherAlertObserver.class);
    }

    @Test
    @DisplayName("should notify all registered observers")
    void shouldNotifyAllRegisteredObservers() {
        monitor.registerObserver(observer1);
        monitor.registerObserver(observer2);

        WeatherCondition alert = new WeatherCondition(WeatherSeverity.WARNING, "Strong winds", "IST", LocalDateTime.now());
        monitor.processWeatherUpdate(alert);

        verify(observer1, times(1)).onWeatherAlert(alert);
        verify(observer2, times(1)).onWeatherAlert(alert);
    }

    @Test
    @DisplayName("should not notify removed observers")
    void shouldNotNotifyRemovedObservers() {
        monitor.registerObserver(observer1);
        monitor.registerObserver(observer2);
        monitor.removeObserver(observer1);

        WeatherCondition alert = new WeatherCondition(WeatherSeverity.ADVISORY, "Rain", "ESB", LocalDateTime.now());
        monitor.processWeatherUpdate(alert);

        verify(observer1, never()).onWeatherAlert(any());
        verify(observer2, times(1)).onWeatherAlert(alert);
    }

    @Test
    @DisplayName("should handle dangerous weather")
    void shouldHandleDangerousWeather() {
        // Here we can mock a specific observer like FlightStatusManager that implements WeatherAlertObserver
        WeatherAlertObserver flightStatusManager = mock(WeatherAlertObserver.class);
        monitor.registerObserver(flightStatusManager);

        WeatherCondition alert = new WeatherCondition(WeatherSeverity.DANGER, "Hurricane", "JFK", LocalDateTime.now());
        monitor.processWeatherUpdate(alert);

        verify(flightStatusManager, times(1)).onWeatherAlert(alert);
    }
}
