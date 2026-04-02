package com.ajay.insights.controller;

import com.ajay.insights.dto.CommentDto;
import com.ajay.insights.request.CommentCreatedRequest;
import com.ajay.insights.request.CommentUpdatedRequest;
import com.ajay.insights.response.CommentResponse;
import com.ajay.insights.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;
    @PostMapping("/posts/{postId}/users/{userId}")
    public ResponseEntity<CommentResponse> createComment(@RequestBody CommentCreatedRequest request,
                                                         @PathVariable Long postId,
                                                         @PathVariable Long userId){
        CommentDto commentDto=this.commentService
                .addComment(postId,request,userId);
        CommentResponse createResponse=
                CommentResponse.builder()
                        .postId(commentDto.getPostId())
                        .content(commentDto.getContent())
                        .userId(commentDto.getUserId())
                        .build();
        return ResponseEntity.ok(createResponse);
    }

    @PutMapping("/posts/{postId}")
    public ResponseEntity<CommentResponse> updateComment(@RequestBody CommentUpdatedRequest request,
                                                         @PathVariable Long postId){
        CommentDto commentDto=this.commentService
                .updateComment(postId,request);
        CommentResponse createResponse=
                CommentResponse.builder()
                        .postId(commentDto.getPostId())
                        .content(commentDto.getContent())
                        .userId(commentDto.getUserId())
                        .build();
        return ResponseEntity.ok(createResponse);
    }

    @GetMapping("/comments/{id}")
    public ResponseEntity<CommentResponse> getComment(@PathVariable Long id){
        CommentDto commentDto=this.commentService
                .getCommentById(id);
        CommentResponse createResponse=
                CommentResponse.builder()
                        .postId(commentDto.getPostId())
                        .content(commentDto.getContent())
                        .userId(commentDto.getUserId())
                        .build();
        return ResponseEntity.status(HttpStatus.FOUND).body(createResponse);
    }

    @GetMapping("/posts/{postId}")
    public ResponseEntity<Page<CommentResponse>>  getCommentByPostId(@PathVariable Long postId, Pageable pageable){
        Page<CommentResponse> commentResponses=
                this.commentService.getCommentsByPost(postId,pageable)
                        .map(commentDto -> CommentResponse
                                .builder()
                                .postId(commentDto.getPostId())
                                .userId(commentDto.getUserId())
                                .content(commentDto.getContent()).build());


        return ResponseEntity.ok(commentResponses);
    }

    @DeleteMapping("/comments/{id}")
    public ResponseEntity<String> deleteComment(@PathVariable Long id){
        this.commentService.deleteComment(id);
        return new ResponseEntity<>("comments deleted with comment id"+id,HttpStatus.OK);
    }


}
