package com.nimblix.Schoolprep.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FuelLogDto {
    private Long id;
    private Long driverId;
    private double fuelAmount;
    private double distanceCovered;
    private String date;
}
