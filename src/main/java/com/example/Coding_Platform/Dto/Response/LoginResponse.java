package com.example.Coding_Platform.Dto.Response;


import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class LoginResponse {

    public String accessToken;
    public String tokenType;
    public UserResponse user;
}
