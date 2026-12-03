package com.example.Coding_Platform.Service.Jwt;

import com.example.Coding_Platform.Entity.User;
import org.springframework.security.core.userdetails.UserDetails;

public interface JwtService {
    String generateToken(User user);
    String extractUsername(String token);
    boolean isTokenValid(String token, UserDetails userDetails);

}
