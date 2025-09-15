package com.nimblix.Schoolprep.dto;

import java.util.List;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AttendanceDto {
    private Long id;
    private Long userId; // can be studentId or teacherId
    private String date;
    private boolean present;
	public List<GradeDto> getStudentIds() {
		// TODO Auto-generated method stub
		return null;
	}
}
