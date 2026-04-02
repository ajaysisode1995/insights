package com.ajay.insights.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserSummaryDto {
    private Long id;
    private String firstName;
    private String lastName;

    // Convenience field - often very useful in frontend/templates
    private String fullName;

    private String email;

    // Optional - if you want to show a short bio snippet
    private String aboutShort;
}
