package com.nimblix.Schoolprep.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class McqTestDto {
    private Long id;
    private String title;
    private Long classId;
    private String resultPublished; // "true"/"false"
}
