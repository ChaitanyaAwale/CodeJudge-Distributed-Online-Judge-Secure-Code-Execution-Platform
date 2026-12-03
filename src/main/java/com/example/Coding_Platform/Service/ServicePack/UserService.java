package com.example.Coding_Platform.Service.ServicePack;

import com.example.Coding_Platform.Dto.Response.UserResponse;
import org.springframework.security.core.userdetails.UserDetails;

public interface UserService {

    UserResponse getCurrentUser(String email);
}
