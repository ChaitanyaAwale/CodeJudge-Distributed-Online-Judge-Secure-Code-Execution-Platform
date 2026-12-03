package com.example.Coding_Platform.Dto.Request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SignupRequest {
    @NotBlank(message = "Name is required")
    @Size(min=3,max=100,message = "Name must be in 3 to 100 of length")
    private String fullName;

    @NotBlank(message = "email cannot be empty")
    @Size(min=5,max=100,message = "Email must be of length from 5 to 100")
    @Email(message = "enter a valid email")
    private String email;

    @NotBlank
    @Size(min=5,max=20,message = "the password must be of length 5 to 20")
    private String password;
}
