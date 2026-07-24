package com.aeromanager.web.dto;

import com.aeromanager.domain.enums.WeatherSeverity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record WeatherAlertRequest(
        @NotNull WeatherSeverity severity,
        @NotBlank String description,
        @NotBlank @Size(min = 3, max = 3) String affectedAirport
) {}
