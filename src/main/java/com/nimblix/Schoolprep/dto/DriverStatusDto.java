package com.nimblix.Schoolprep.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DriverStatusDto {
    private String status; // e.g., "On Duty", "Off Duty"
}
