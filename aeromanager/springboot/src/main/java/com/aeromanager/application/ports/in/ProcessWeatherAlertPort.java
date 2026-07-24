package com.aeromanager.application.ports.in;

import com.aeromanager.domain.valueobjects.WeatherCondition;

public interface ProcessWeatherAlertPort {
    void processAlert(WeatherCondition condition);
}
