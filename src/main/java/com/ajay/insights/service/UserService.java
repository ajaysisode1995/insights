package com.ajay.insights.service;

import com.ajay.insights.dto.UserDto;
import com.ajay.insights.request.LoginRequest;
import com.ajay.insights.request.UserRegistrationRequest;
import com.ajay.insights.request.UserUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {
    UserDto registerUser(UserRegistrationRequest userDto);
    UserDto getUserById(Long id);
    UserDto getUserByEmail(String email);
    UserDto updateUser(Long id, UserUpdateRequest request);
    void deleteUser(Long id);
    Page<UserDto> getAllUsers(Pageable pageable);

    UserDto loginUser(LoginRequest request);

    void forgotPassword(String email);
}
