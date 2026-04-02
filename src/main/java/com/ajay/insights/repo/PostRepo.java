package com.ajay.insights.repo;

import com.ajay.insights.entity.Post;
import com.ajay.insights.request.PostStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface PostRepo extends JpaRepository<Post,Long> {
    Optional<Post> findBySlug(String slug);
    Page<Post> findByStatus(PostStatus status, Pageable pageable);
    Page<Post> findByAuthorId(Long authorId, Pageable pageable);
    @Query("SELECT p FROM Post p JOIN p.categories c WHERE c.name = :categoryName AND p.status = :status")
    Page<Post> findByCategoryNameAndStatus(String categoryName, PostStatus status, Pageable pageable);

}
