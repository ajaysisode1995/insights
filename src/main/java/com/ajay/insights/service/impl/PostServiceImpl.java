package com.ajay.insights.service.impl;

import com.ajay.insights.entity.Category;
import com.ajay.insights.entity.Post;
import com.ajay.insights.entity.User;
import com.ajay.insights.exception.ResourceNotFoundException;
import com.ajay.insights.mapper.GenericMapper;
import com.ajay.insights.repo.CategoryRepo;
import com.ajay.insights.repo.PostRepo;
import com.ajay.insights.repo.UserRepo;
import com.ajay.insights.request.PostCreateRequest;
import com.ajay.insights.request.PostStatus;
import com.ajay.insights.request.PostUpdateRequest;
import com.ajay.insights.response.PostResponse;
import com.ajay.insights.service.PostService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PostServiceImpl implements PostService {
    private final PostRepo postRepo;
    private final UserRepo userRepo;
    private final CategoryRepo categoryRepo;
    private final SlugService slugService;
    private final GenericMapper mapper;

    public PostServiceImpl(PostRepo postRepo, UserRepo userRepo, CategoryRepo categoryRepo, SlugService slugService, GenericMapper mapper) {
        this.postRepo = postRepo;
        this.userRepo = userRepo;
        this.categoryRepo = categoryRepo;
        this.slugService = slugService;
        this.mapper = mapper;
    }

    @Override
    public PostResponse createPost(PostCreateRequest request, Long authorId) {
       User author= this.userRepo.findById(authorId)
                .orElseThrow(()-> new ResourceNotFoundException("User", "USER_ID",authorId));

       Post post= Post.builder()
               .title(request.getTitle())
               .content(request.getContent())
               .slug(this.slugService.generateUniqueSlug(request.getTitle()))
               .status(request.getStatus() != null ? request.getStatus() : PostStatus.DRAFT)
               .author(author)
               .publishedAt(request.getStatus() == PostStatus.PUBLISHED ? LocalDateTime.now():null)
               .build();

       if(request.getCategoryIds() != null && !request.getCategoryIds().isEmpty()){

           List<Category> categories = this.categoryRepo.findAllById(request.getCategoryIds());
           post.getCategories().addAll(categories);
       }
        Post postSaved=this.postRepo.save(post);
        return this.mapper.convertToDto(postSaved, PostResponse.class);
    }
    @Override
    public PostResponse getPostById(Long id) {
        return this.postRepo.findById(id)
                .map(p->this.mapper.convertToDto(p,PostResponse.class))
                .orElseThrow(()-> new ResourceNotFoundException("Post","POST_ID",id));
    }

    @Override
    public PostResponse getPostBySlug(String slug) {
        return this.postRepo.findBySlug(slug)
                .map(p->this.mapper.convertToDto(p,PostResponse.class))
                .orElseThrow(()-> new RuntimeException("Slug not found with NAME::"+slug));
    }

    @Override
    public PostResponse updatePost(Long id, PostUpdateRequest request) {
        Post postFromDB=this.postRepo.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Post","POST_ID",id));
        if(request.getTitle() != null){
            postFromDB.setTitle(request.getTitle());
            postFromDB.setSlug(this.slugService.generateUniqueSlug(request.getTitle()));
        }

        if(request.getContent() != null) postFromDB.setContent(request.getContent());

        if(request.getStatus() != null){
            postFromDB.setStatus(request.getStatus());
            if(request.getStatus() == PostStatus.PUBLISHED && postFromDB.getPublishedAt() == null){
                postFromDB.setPublishedAt(LocalDateTime.now());
            }
        }
        if(request.getCategoryIds() != null){

            List<Category> newCategories = this.categoryRepo.findAllById(request.getCategoryIds());
            postFromDB.getCategories().clear();
            postFromDB.getCategories().addAll(newCategories);  // ✅ Use List directly
        }

        Post postUpdated=this.postRepo.save(postFromDB);
        return this.mapper.convertToDto(postUpdated,PostResponse.class);
    }

    @Override
    public void deletePost(Long id) {
        if(!postRepo.existsById(id)){
            throw new ResourceNotFoundException("User","USER_ID",id);
        }
        postRepo.deleteById(id);
    }

    @Override
    public Page<PostResponse> getAllPosts(Pageable pageable) {
        return this.postRepo.findAll(pageable)
                .map(p->this.mapper.convertToDto(p,PostResponse.class));
    }

    @Override
    public Page<PostResponse> getPostsByAuthor(Long authorId, Pageable pageable) {
        return this.postRepo.findByAuthorId(authorId, pageable)
                .map(p->this.mapper.convertToDto(p, PostResponse.class));
    }

    @Override
    public Page<PostResponse> getPostsByStatus(PostStatus status, Pageable pageable) {
        return this.postRepo.findByStatus(status, pageable)
                .map(p->this.mapper.convertToDto(p,PostResponse.class));
    }

    @Override
    public Page<PostResponse> getPostsByCategory(String categoryName,PostStatus postStatus, Pageable pageable) {

        return this.postRepo.findByCategoryNameAndStatus(categoryName,postStatus,pageable)
                .map(p->this.mapper.convertToDto(p, PostResponse.class));
    }
}
