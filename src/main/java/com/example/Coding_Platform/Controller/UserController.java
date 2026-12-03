package com.example.Coding_Platform.Controller;

import com.example.Coding_Platform.Dto.Response.UserResponse;
import com.example.Coding_Platform.Service.ServicePack.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserService userService;

    @GetMapping("/me")
    public ResponseEntity<UserResponse> getCurrentUser(@AuthenticationPrincipal UserDetails userDetails)
    {
        UserResponse userResponse=userService.getCurrentUser(userDetails.getUsername());
        return ResponseEntity.ok(userResponse);
    }
}
