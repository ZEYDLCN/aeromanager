package com.aeromanager.web.dto;

import com.aeromanager.domain.enums.AircraftType;
import com.aeromanager.domain.enums.CrewRole;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.Set;

public record CreateCrewMemberRequest(
        @NotBlank String firstName,
        @NotBlank String lastName,
        @NotNull CrewRole role,
        @NotEmpty Set<AircraftType> qualifiedAircraftTypes
) {}
