package com.nimblix.Schoolprep.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Exam {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String subject;       // e.g., Mathematics, Physics
    private String date;          // e.g., "2025-09-15"
    private String time;          // e.g., "10:00 AM"
}
