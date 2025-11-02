package com.example.archi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.archi.models.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
    boolean existsByEmail(String email);
}
