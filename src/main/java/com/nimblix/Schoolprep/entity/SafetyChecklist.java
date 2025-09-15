package com.nimblix.Schoolprep.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "safety_checklists")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SafetyChecklist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long driverId; // reference to driver

    private boolean brakesChecked;

    private boolean lightsWorking;

    private boolean tiresChecked;

    private boolean emergencyKitAvailable;

    private LocalDate date;
}
