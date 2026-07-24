package com.aeromanager.domain.entities;

import com.aeromanager.domain.enums.AircraftType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.EqualsAndHashCode;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@ToString
public class Aircraft {
    private Long id;
    private String registration;
    private AircraftType type;

    public int getCapacity() {
        return type != null ? type.getCapacity() : 0;
    }

    public int getRequiredCabinCrew() {
        return type != null ? type.getRequiredCabinCrew() : 0;
    }
}
