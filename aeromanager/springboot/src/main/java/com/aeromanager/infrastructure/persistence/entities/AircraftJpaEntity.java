package com.aeromanager.infrastructure.persistence.entities;

import com.aeromanager.domain.enums.AircraftType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "aircraft")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AircraftJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String registration;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AircraftType type;
}
