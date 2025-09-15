package com.nimblix.Schoolprep.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AssignmentDto {
    private Long id;
    private String title;
    private String description;
    private Long classId;
    private String dueDate;
    private String grade; // optional for graded assignments
	public Long getId;
}
