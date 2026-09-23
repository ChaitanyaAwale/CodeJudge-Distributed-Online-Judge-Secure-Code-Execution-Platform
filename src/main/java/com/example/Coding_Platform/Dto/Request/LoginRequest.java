package com.example.Coding_Platform.Dto.Request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

@Getter
@Setter
public class LoginRequest {

    @NotBlank(message = "email is required")
    @Email(message = "Enter a valid email")
    private String email;

    @NotBlank(message = "Enter a valid password")
    private String password;

}
