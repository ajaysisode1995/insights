package com.ajay.insights.dto;

import com.ajay.insights.request.PostStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Set;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PostDto {
    private String title;
    private String content;
    private String slug;
    private PostStatus status;
    private UserDto author;
    private Set<Long> categoryIds;
    private LocalDateTime publishedAt;
}
