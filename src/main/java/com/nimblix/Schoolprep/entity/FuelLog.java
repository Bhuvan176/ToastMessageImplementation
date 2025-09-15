package com.nimblix.Schoolprep.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "fuel_logs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FuelLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long driverId; // reference to driver

    private double litersFilled;

    private double odometerReading; // km reading

    private double cost; // fuel cost

    private LocalDate date;
}
