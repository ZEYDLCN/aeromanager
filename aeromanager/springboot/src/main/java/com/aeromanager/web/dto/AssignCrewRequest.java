package com.aeromanager.web.dto;

import jakarta.validation.constraints.NotNull;

public record AssignCrewRequest(
        @NotNull Long crewMemberId
) {}
