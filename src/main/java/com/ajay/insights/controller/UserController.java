package com.ajay.insights.controller;

import com.ajay.insights.dto.UserDto;
import com.ajay.insights.request.UserRegistrationRequest;
import com.ajay.insights.request.UserUpdateRequest;
import com.ajay.insights.response.UserResponse;
import com.ajay.insights.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/")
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

    @GetMapping("/{userId}")
    public ResponseEntity<UserResponse> getUser(@PathVariable Long userId) {
        UserDto getUser = this.userService.getUserById(userId);
        UserResponse userResponse = UserResponse
                .builder()
                .id(getUser.getId())
                .firstName(getUser.getFirstName())
                .lastName(getUser.getLastName())
                .email(getUser.getEmail())
                .about(getUser.getAbout())
                .build();

        return ResponseEntity.status(HttpStatus.FOUND).body(userResponse);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<UserResponse> getUserByEmail(@PathVariable String email) {
        UserDto getUser = this.userService.getUserByEmail(email);
        UserResponse userResponse = UserResponse
                .builder()
                .id(getUser.getId())
                .firstName(getUser.getFirstName())
                .lastName(getUser.getLastName())
                .email(getUser.getEmail())
                .about(getUser.getAbout())
                .build();

        return ResponseEntity.ok(userResponse);
    }

    @PutMapping("/{userId}")
    public ResponseEntity<UserResponse> updateUser(@PathVariable Long userId, @RequestBody UserUpdateRequest request) {
        UserDto updatedUser = this.userService.updateUser(userId, request);
        UserResponse userResponse = UserResponse
                .builder()
                .id(updatedUser.getId())
                .firstName(updatedUser.getFirstName())
                .lastName(updatedUser.getLastName())
                .email(updatedUser.getEmail())
                .about(updatedUser.getAbout())
                .build();

        return ResponseEntity.ok(userResponse);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long userId) {
        this.userService.deleteUser(userId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/")
    public ResponseEntity<Page<UserResponse>> getAllUsers(Pageable pageable) {
        Page<UserDto> users = this.userService.getAllUsers(pageable);
        Page<UserResponse> userResponses = users.map(user -> UserResponse
                .builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .about(user.getAbout())
                .build());

        return ResponseEntity.ok(userResponses);
    }
}
