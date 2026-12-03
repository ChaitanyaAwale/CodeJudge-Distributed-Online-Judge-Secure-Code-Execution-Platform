package com.example.Coding_Platform.Service.ServicePack;

import com.example.Coding_Platform.Dto.Request.LoginRequest;
import com.example.Coding_Platform.Dto.Request.SignupRequest;
import com.example.Coding_Platform.Dto.Response.LoginResponse;
import com.example.Coding_Platform.Dto.Response.UserResponse;

public interface AuthService {


    UserResponse signup(SignupRequest signupdto);
    LoginResponse login(LoginRequest requestdto);
}
