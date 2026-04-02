package com.ajay.insights.service.impl;

import com.ajay.insights.dto.CommentDto;
import com.ajay.insights.entity.Comment;
import com.ajay.insights.entity.Post;
import com.ajay.insights.entity.User;
import com.ajay.insights.exception.ResourceNotFoundException;
import com.ajay.insights.mapper.GenericMapper;
import com.ajay.insights.repo.CommentRepo;
import com.ajay.insights.repo.PostRepo;
import com.ajay.insights.repo.UserRepo;
import com.ajay.insights.request.CommentCreatedRequest;
import com.ajay.insights.request.CommentUpdatedRequest;
import com.ajay.insights.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {
    private final CommentRepo commentRepo;
    private final PostRepo postRepo;
    private final UserRepo userRepo;
    private final GenericMapper mapper;

    @Override
    public CommentDto addComment(Long postId, CommentCreatedRequest request, Long userId) {
        Post postFromDB=this.postRepo.findById(postId)
                .orElseThrow(()->new ResourceNotFoundException("Posts","POSTID",postId));
        User userFromDB=this.userRepo.findById(userId)
                .orElseThrow(()->new ResourceNotFoundException("User","USERID",userId));
        Comment newComment=Comment.builder()
                .content(request.getContent())
                .post(postFromDB)
                .user(userFromDB)
                .build();
        com.ajay.insights.entity.Comment commentSaved =this.commentRepo.save(newComment);

        return this.mapper.convertToDto(commentSaved,CommentDto.class);
    }

    @Override
    public CommentDto getCommentById(Long id) {
        Comment commentFromDB=
                this.commentRepo.findById(id)
                        .orElseThrow(()-> new ResourceNotFoundException("Comment","COMMENTID",id));
        return this.mapper.convertToDto(commentFromDB,CommentDto.class);
    }

    @Override
    public Page<CommentDto> getCommentsByPost(Long postId, Pageable pageable) {
        return this.mapper.convertPageToDto
                (this.commentRepo.findByPostId(postId,pageable), CommentDto.class);
    }

    @Override
    public CommentDto updateComment(Long id, CommentUpdatedRequest request) {
        com.ajay.insights.entity.Comment commentFromDB =this.commentRepo.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Comment","COMMENTID",id));

        commentFromDB.setContent(request.getContent());
        Comment commendSaved=this.commentRepo.save(commentFromDB);
        return this.mapper.convertToDto(commendSaved, CommentDto.class);
    }

    @Override
    public void deleteComment(Long id) {
        com.ajay.insights.entity.Comment commentFromDB =this.commentRepo.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Comment","COMMENTID",id));
        this.commentRepo.delete(commentFromDB);
    }
}
