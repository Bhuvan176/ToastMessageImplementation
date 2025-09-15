package com.nimblix.Schoolprep.service;

import com.nimblix.Schoolprep.dto.LoginDto;
import com.nimblix.Schoolprep.dto.SignupDto;
import com.nimblix.Schoolprep.entity.User;
import com.nimblix.Schoolprep.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    public SignupDto signup(SignupDto dto) {
        if (userRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }
        User user = User.builder()
                .email(dto.getEmail())
                .password(dto.getPassword()) // ideally, encode password
                .role(dto.getRole())
                .build();

        userRepository.save(user);
        return dto;
    }

    public String login(LoginDto dto) {
        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!user.getPassword().equals(dto.getPassword())) { // ideally, match encoded password
            throw new RuntimeException("Invalid credentials");
        }

        // TODO: generate JWT token
        return "dummy-jwt-token";
    }
}
