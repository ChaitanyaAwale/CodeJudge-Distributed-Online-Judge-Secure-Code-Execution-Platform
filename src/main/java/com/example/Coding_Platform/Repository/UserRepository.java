package com.example.Coding_Platform.Repository;

import com.example.Coding_Platform.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {


    Optional<User> findByEmail(String fullName);

    boolean existsByEmail(String email);
}
