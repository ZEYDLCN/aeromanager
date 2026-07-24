package com.aeromanager.application.observers;

import com.aeromanager.domain.valueobjects.WeatherCondition;

public interface WeatherAlertObserver {
    void onWeatherAlert(WeatherCondition condition);
}
