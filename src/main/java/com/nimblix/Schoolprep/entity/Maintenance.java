package com.nimblix.Schoolprep.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "maintenance")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Maintenance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String vehicleNumber;

    private String description;

    private String scheduleDate;

    private String priority; // High, Medium, Low
}
