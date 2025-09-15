package com.nimblix.Schoolprep.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nimblix.Schoolprep.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);  // ✅ must return Optional<User>
}
