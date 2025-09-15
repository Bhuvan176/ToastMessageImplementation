package com.nimblix.Schoolprep.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "mcq_tests")
public class McqTest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private Long classId; // link to class

    private boolean resultPublished; // true if results are published
}
