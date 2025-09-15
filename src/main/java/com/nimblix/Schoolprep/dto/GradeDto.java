package com.nimblix.Schoolprep.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GradeDto {
    private Long id;
    private Long studentId;
    private String subject;
    private String grade; // e.g., "A+", "B"
}
