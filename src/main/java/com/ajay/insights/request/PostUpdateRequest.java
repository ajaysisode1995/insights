package com.ajay.insights.request;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PostUpdateRequest {
//    @Size(min = 3, max = 200, message = "Title must be between 3 and 200 characters")
    private String title;           // optional
//    @Size(max = 10000, message = "Content is too long")
    private String content;         // optional

    private PostStatus status;      // optional - can change draft ↔ published

    private Set<Long> categoryIds;
}
