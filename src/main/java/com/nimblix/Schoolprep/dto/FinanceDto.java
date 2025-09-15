package com.nimblix.Schoolprep.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FinanceDto {
    private Long id;
    private Long studentId;
    private Double amount;
    private String paymentDate;
    private String status; // Paid / Pending
}
