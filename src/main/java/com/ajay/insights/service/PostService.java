package com.ajay.insights.service;

import com.ajay.insights.request.PostCreateRequest;
import com.ajay.insights.request.PostStatus;
import com.ajay.insights.request.PostUpdateRequest;
import com.ajay.insights.response.PostResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PostService {
    PostResponse createPost(PostCreateRequest request, Long authorId);
    PostResponse getPostById(Long id);
    PostResponse getPostBySlug(String slug);
    PostResponse updatePost(Long id, PostUpdateRequest request);
    void deletePost(Long id);
    Page<PostResponse> getAllPosts(Pageable pageable);
    Page<PostResponse> getPostsByAuthor(Long authorId, Pageable pageable);
    Page<PostResponse> getPostsByStatus(PostStatus status, Pageable pageable);
    Page<PostResponse> getPostsByCategory(String categoryName,PostStatus postStatus, Pageable pageable);
}
