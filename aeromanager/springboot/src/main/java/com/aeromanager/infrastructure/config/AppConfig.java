package com.aeromanager.infrastructure.config;

import com.aeromanager.application.observers.CrewNotificationHandler;
import com.aeromanager.application.observers.FlightStatusManager;
import com.aeromanager.application.observers.WeatherAlertMonitor;
import com.aeromanager.domain.rules.CrewCompositionPolicy;
import com.aeromanager.domain.rules.FlightDutyTimePolicy;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public FlightDutyTimePolicy flightDutyTimePolicy() {
        return new FlightDutyTimePolicy();
    }
    
    @Bean
    public CrewCompositionPolicy crewCompositionPolicy() {
        return new CrewCompositionPolicy();
    }
    
    @Bean
    CommandLineRunner registerObservers(WeatherAlertMonitor monitor,
                                        CrewNotificationHandler crewHandler,
                                        FlightStatusManager flightStatusManager) {
        return args -> {
            monitor.registerObserver(crewHandler);
            monitor.registerObserver(flightStatusManager);
        };
    }
}
