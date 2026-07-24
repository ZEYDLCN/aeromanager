package com.aeromanager.infrastructure.persistence.entities;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.time.LocalDateTime;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DutyPeriodEmbeddable {
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private double flightHours;
}
