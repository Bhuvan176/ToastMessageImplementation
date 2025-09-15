package com.nimblix.Schoolprep.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExamDto {
    private Long id;
    private String subject;
    private String date;
    private String time;
    private String location;
    private String status; // e.g., "Scheduled", "Completed"
}
