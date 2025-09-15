package com.nimblix.Schoolprep.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "finances")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Finance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long studentId;

    private double amount;

    private String paymentDate;

    private String paymentMode; // Cash, UPI, Card, etc.
}
