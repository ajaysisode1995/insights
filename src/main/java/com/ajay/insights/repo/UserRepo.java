package com.ajay.insights.repo;

import com.ajay.insights.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepo extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);
    boolean existsByEmail(String normalizedEmail);
    Optional<User> findByResetToken(String resetToken);
}
