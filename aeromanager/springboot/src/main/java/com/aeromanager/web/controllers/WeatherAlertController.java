package com.aeromanager.web.controllers;

import com.aeromanager.application.ports.in.ProcessWeatherAlertPort;
import com.aeromanager.domain.valueobjects.WeatherCondition;
import com.aeromanager.web.dto.WeatherAlertRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/weather")
@Tag(name = "Weather Alerts", description = "Endpoints for processing weather alerts")
@RequiredArgsConstructor
public class WeatherAlertController {

    private final ProcessWeatherAlertPort processWeatherAlertPort;

    @PostMapping("/alerts")
    @Operation(summary = "Process a new weather alert")
    public ResponseEntity<Void> processAlert(@Valid @RequestBody WeatherAlertRequest request) {
        WeatherCondition condition = new WeatherCondition(
                request.severity(),
                request.description(),
                request.affectedAirport(),
                LocalDateTime.now()
        );
        processWeatherAlertPort.processAlert(condition);
        return ResponseEntity.accepted().build();
    }
}
