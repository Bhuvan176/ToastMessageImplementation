package com.nimblix.Schoolprep.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// DTO for signup request
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SignupDto {
    private String email;
    private String password;
    private String fullName; // optional, depending on your app
    private String role;
}
