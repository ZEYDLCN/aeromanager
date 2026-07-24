package com.aeromanager.web.dto;

import jakarta.validation.constraints.NotBlank;

public record UpdateFlightStatusRequest(
        @NotBlank String action
) {}
