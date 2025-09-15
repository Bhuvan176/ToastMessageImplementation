package com.nimblix.Schoolprep.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "assignments")
public class Assignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    private Long classId; // link to class

    private Long studentId; // optional: if assignment is assigned to a student

    private String grade; // e.g., A+, B, or null if not graded

    private String submitted; // true if student submitted

	
}
