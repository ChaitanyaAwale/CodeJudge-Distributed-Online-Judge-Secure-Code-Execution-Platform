package com.example.Coding_Platform.Service.ServicesImpl;

import com.example.Coding_Platform.Dto.Response.UserResponse;
import com.example.Coding_Platform.Entity.User;
import com.example.Coding_Platform.Repository.UserRepository;
import com.example.Coding_Platform.Service.ServicePack.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Override
    @Transactional(readOnly = true)
    public UserResponse getCurrentUser(String email) {
        User user=userRepository.findByEmail(email).orElseThrow(()->new RuntimeException("User not found exception"));
        return UserResponse.builder()
                .id(user.getId())
                .fullName(user.getFullname())
                .email(user.getEmail()).role(user.getRole()).active(user.getActive()).createdAt(user.getCreatedAt()).build();

    }
}
