package com.example.Coding_Platform.Service.ServicesImpl;

import com.example.Coding_Platform.Dto.Request.LoginRequest;
import com.example.Coding_Platform.Dto.Request.SignupRequest;
import com.example.Coding_Platform.Dto.Response.LoginResponse;
import com.example.Coding_Platform.Dto.Response.UserResponse;
import com.example.Coding_Platform.Entity.User;
import com.example.Coding_Platform.Enum.Role;
import com.example.Coding_Platform.Repository.UserRepository;
import com.example.Coding_Platform.Service.Jwt.JwtService;
import com.example.Coding_Platform.Service.ServicePack.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Locale;


@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResponse signup(SignupRequest signupdto) {

        String email = signupdto.getEmail().trim().toLowerCase(Locale.ROOT);
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("User is Already present ");
        }

        User user = User.builder()
                .fullname(signupdto.getFullName())
                .email(email)
                .password(passwordEncoder.encode(signupdto.getPassword()))
                .role(Role.USER)
                .build();
        User savedUser = userRepository.save(user);

        // Return response DTO
        return UserResponse.builder()
                .id(savedUser.getId())
                .fullName(savedUser.getFullname())
                .email(savedUser.getEmail())
                .role(savedUser.getRole())
                .active(savedUser.getActive())
                .createdAt(savedUser.getCreatedAt())
                .build();

    }

    @Override
    public LoginResponse login(LoginRequest requestdto) {

        String email= requestdto.getEmail();
        User user=userRepository.findByEmail(email).orElseThrow(()->new RuntimeException());
        // 3. Check account status
        if (!Boolean.TRUE.equals(user.getActive())) {
            throw new DisabledException("Your account is disabled");
        }

        // 4. Verify password
        if (!passwordEncoder.matches(requestdto.getPassword(), user.getPassword())) {
            throw new BadCredentialsException("Invalid email or password");
        }

        // 5. Generate JWT
        String token = jwtService.generateToken(user);

        // 6. Build user response
        UserResponse userResponse = UserResponse.builder()
                .id(user.getId())
                .fullName(user.getFullname())
                .email(user.getEmail())
                .role(user.getRole())
                .active(user.getActive())
                .createdAt(user.getCreatedAt())
                .build();

        // 7. Return login response
        return LoginResponse.builder()
                .accessToken(token)
                .tokenType("Bearer")
                .user(userResponse)
                .build();
    }

    }


