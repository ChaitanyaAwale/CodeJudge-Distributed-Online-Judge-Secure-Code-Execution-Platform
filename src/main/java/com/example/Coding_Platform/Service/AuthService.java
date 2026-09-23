package com.example.Coding_Platform.Service;

import com.example.Coding_Platform.Dto.Response.UserResponse;
import com.example.Coding_Platform.Repository.UserRepostiory;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepostiory userRepostiory;
    private final PasswordEncoder passwordEncoder;

    public UserResponse signup(Sign)
}
