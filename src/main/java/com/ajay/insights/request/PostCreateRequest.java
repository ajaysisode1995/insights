package com.ajay.insights.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PostCreateRequest {
    private String title;

//    @NotBlank(message = "Content is required")
//    @Size(min = 10, max = 30000, message = "Content must be between 10 and 30,000 characters")
    private String content;

//    @NotNull(message = "Status is required")
    private PostStatus status;

    private Set<Long> categoryIds;
}
