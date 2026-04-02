package com.ajay.insights.controller;

import com.ajay.insights.request.PostCreateRequest;
import com.ajay.insights.request.PostStatus;
import com.ajay.insights.request.PostUpdateRequest;
import com.ajay.insights.response.PostResponse;
import com.ajay.insights.service.PostService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/posts")
public class PostController {
    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @PostMapping("/{authorId}")
    public ResponseEntity<PostResponse> createPost(@RequestBody PostCreateRequest request, @PathVariable Long authorId) {
        PostResponse postCreated = this.postService.createPost(request, authorId);
        return ResponseEntity.status(HttpStatus.CREATED).body(postCreated);
    }

    @GetMapping("/{postId}")
    public ResponseEntity<PostResponse> getPost(@PathVariable Long postId) {
        PostResponse post = this.postService.getPostById(postId);
        return ResponseEntity.status(HttpStatus.FOUND).body(post);
    }

    @GetMapping("/slug/{slug}")
    public ResponseEntity<PostResponse> getPostBySlug(@PathVariable String slug) {
        PostResponse post = this.postService.getPostBySlug(slug);
        return ResponseEntity.ok(post);
    }

    @PutMapping("/{postId}")
    public ResponseEntity<PostResponse> updatePost(@PathVariable Long postId, @RequestBody PostUpdateRequest request) {
        PostResponse updatedPost = this.postService.updatePost(postId, request);
        return ResponseEntity.ok(updatedPost);
    }

    @DeleteMapping("/{postId}")
    public ResponseEntity<Void> deletePost(@PathVariable Long postId) {
        this.postService.deletePost(postId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/")
    public ResponseEntity<Page<PostResponse>> getAllPosts(Pageable pageable) {
        Page<PostResponse> posts = this.postService.getAllPosts(pageable);
        return ResponseEntity.ok(posts);
    }

    @GetMapping("/author/{authorId}")
    public ResponseEntity<Page<PostResponse>> getPostsByAuthor(@PathVariable Long authorId, Pageable pageable) {
        Page<PostResponse> posts = this.postService.getPostsByAuthor(authorId, pageable);
        return ResponseEntity.ok(posts);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<Page<PostResponse>> getPostsByStatus(@PathVariable PostStatus status, Pageable pageable) {
        Page<PostResponse> posts = this.postService.getPostsByStatus(status, pageable);
        return ResponseEntity.ok(posts);
    }

    @GetMapping("/category/{categoryName}")
    public ResponseEntity<Page<PostResponse>> getPostsByCategory(
            @PathVariable String categoryName,
            @RequestParam PostStatus postStatus,
            Pageable pageable) {
        Page<PostResponse> posts = this.postService.getPostsByCategory(categoryName, postStatus, pageable);
        return ResponseEntity.ok(posts);
    }
}
