package com.ajay.insights.service;

import com.ajay.insights.dto.CommentDto;
import com.ajay.insights.request.CommentCreatedRequest;
import com.ajay.insights.request.CommentUpdatedRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CommentService {
    CommentDto addComment(Long postId, CommentCreatedRequest request, Long userId);
    CommentDto getCommentById(Long id);
    Page<CommentDto> getCommentsByPost(Long postId, Pageable pageable);
    CommentDto updateComment(Long id, CommentUpdatedRequest request);
    void deleteComment(Long id);
}
