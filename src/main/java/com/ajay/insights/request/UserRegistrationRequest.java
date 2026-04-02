package com.ajay.insights.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserRegistrationRequest {
//    @NotBlank(message = "First name is required")
//    @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
    private String firstName;

//    @NotBlank(message = "Last name is required")
//    @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
    private String lastName;

//    @NotBlank(message = "Email is required")
//    @Email(message = "Please provide a valid email address")
    private String email;

//    @NotBlank(message = "Password is required")
//    @Size(min = 8, max = 100, message = "Password must be between 8 and 100 characters")
    private String password;

//    @Size(max = 500, message = "About section cannot exceed 500 characters")
    private String about;
}
