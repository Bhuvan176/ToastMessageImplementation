package com.nimblix.Schoolprep.dto;

import lombok.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SafetyChecklistDto {
    private Long id;
    private Long driverId;
    private List<String> checklistItems;
    private String date;
}
