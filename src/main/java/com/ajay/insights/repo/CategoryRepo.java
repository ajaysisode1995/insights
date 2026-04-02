package com.ajay.insights.repo;

import ch.qos.logback.core.testUtil.MockInitialContext;
import com.ajay.insights.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepo extends JpaRepository<Category,Long> {
    boolean existsByName(String name);

    Optional<Category> findByName(String name);
}
