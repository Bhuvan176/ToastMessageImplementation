//package com.nimblix.Schoolprep.controller;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import com.nimblix.Schoolprep.dto.ApiResponse;
//import com.nimblix.Schoolprep.dto.LoginDto;
//import com.nimblix.Schoolprep.dto.SignupDto;
//import com.nimblix.Schoolprep.service.AuthService;
//
//@RestController
//@RequestMapping("/auth")
//public class AuthController {
//
//    @Autowired
//    private AuthService authService;
//
//    @PostMapping("/login")
//    public ResponseEntity<ApiResponse<String>> login(@RequestBody LoginDto loginDto) {
//        try {
//            String jwt = authService.login(loginDto);
//            return ResponseEntity.ok(ApiResponse.<String>builder()
//                    .status("Success")
//                    .message("Login successful.")
//                    .data(jwt)
//                    .build());
//        } catch (Exception e) {
//            return ResponseEntity.badRequest().body(ApiResponse.<String>builder()
//                    .status("Error")
//                    .message("Invalid credentials.")
//                    .data(null)
//                    .build());
//        }
//    }
//
//    @PostMapping("/signup")
//    public ResponseEntity<ApiResponse<SignupDto>> signup(@RequestBody SignupDto signupDto) {
//        try {
//            SignupDto registeredUser = authService.signup(signupDto);
//            return ResponseEntity.ok(ApiResponse.<SignupDto>builder()
//                    .status("Success")
//                    .message("User registered successfully.")
//                    .data(registeredUser)
//                    .build());
//        } catch (RuntimeException e) {
//            return ResponseEntity.badRequest().body(ApiResponse.<SignupDto>builder()
//                    .status("Error")
//                    .message("Signup failed: " + e.getMessage())
//                    .data(null)
//                    .build());
//        }
//    }
//}
package com.nimblix.Schoolprep.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.nimblix.Schoolprep.dto.ApiResponse;
import com.nimblix.Schoolprep.dto.LoginDto;
import com.nimblix.Schoolprep.dto.SignupDto;
import com.nimblix.Schoolprep.service.AuthService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    /**
     * Login endpoint
     * @param loginDto - username and password
     * @return JWT token if credentials are valid
     */
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<String>> login(@RequestBody LoginDto loginDto) {
        try {
            String token = authService.login(loginDto);
            return ResponseEntity.ok(ApiResponse.<String>builder()
                    .status("Success")
                    .message("Login successful")
                    .data(token)
                    .build());
        } catch (Exception ex) {
            return ResponseEntity.badRequest().body(ApiResponse.<String>builder()
                    .status("Error")
                    .message("Invalid credentials")
                    .data(null)
                    .build());
        }
    }

    /**
     * Signup endpoint
     * @param signupDto - username, password, role
     * @return registered user details
     */
    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<SignupDto>> signup(@RequestBody SignupDto signupDto) {
        try {
            SignupDto registeredUser = authService.signup(signupDto);
            return ResponseEntity.ok(ApiResponse.<SignupDto>builder()
                    .status("Success")
                    .message("User registered successfully")
                    .data(registeredUser)
                    .build());
        } catch (RuntimeException ex) {
            return ResponseEntity.badRequest().body(ApiResponse.<SignupDto>builder()
                    .status("Error")
                    .message("Signup failed: " + ex.getMessage())
                    .data(null)
                    .build());
        }
    }
}
