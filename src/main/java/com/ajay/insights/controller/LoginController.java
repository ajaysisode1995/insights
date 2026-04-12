package com.ajay.insights.controller;

import com.ajay.insights.dto.UserDto;
import com.ajay.insights.request.ForgetPasswordRequest;
import com.ajay.insights.request.LoginRequest;
import com.ajay.insights.request.UserRegistrationRequest;
import com.ajay.insights.response.UserResponse;
import com.ajay.insights.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@AllArgsConstructor
public class LoginController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> registerUser(@RequestBody UserRegistrationRequest userDto) {
        UserDto userCreated = this.userService.registerUser(userDto);
        UserResponse userResponse = UserResponse
                .builder()
                .id(userCreated.getId())
                .firstName(userCreated.getFirstName())
                .lastName(userCreated.getLastName())
                .email(userCreated.getEmail())
                .about(userCreated.getAbout())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(userResponse);
    }
    @PostMapping("/login")
    public ResponseEntity<UserResponse> loginUser(@RequestBody LoginRequest request){
        UserDto loggedInUser = this.userService.loginUser(request);

        UserResponse userResponse = UserResponse.builder()
                .id(loggedInUser.getId())
                .firstName(loggedInUser.getFirstName())
                .lastName(loggedInUser.getLastName())
                .email(loggedInUser.getEmail())
                .about(loggedInUser.getAbout())
                .build();

        return ResponseEntity.ok(userResponse);
    }
    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(@RequestBody ForgetPasswordRequest request) {
        userService.forgotPassword(request.email());
        return ResponseEntity.ok("Password reset link has been sent to your email.");
    }
}
