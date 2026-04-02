package com.ajay.insights.controller;

import com.ajay.insights.dto.CategoryDto;
import com.ajay.insights.exception.CategoryAlreadyExistsException;
import com.ajay.insights.request.CategoryCreateRequest;
import com.ajay.insights.request.CategoryUpdateRequest;
import com.ajay.insights.response.CategoryResponse;
import com.ajay.insights.service.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/categories")
public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping("/")
    public ResponseEntity<CategoryResponse> createCategory(@RequestBody CategoryCreateRequest request) {
        CategoryDto categoryCreated = null;
        try {
            categoryCreated = this.categoryService.createCategory(request);
        } catch (CategoryAlreadyExistsException e) {
            throw new RuntimeException(e);
        }
        CategoryResponse categoryResponse = CategoryResponse
                .builder()
                .id(categoryCreated.getId())
                .name(categoryCreated.getName())
                .description(categoryCreated.getDescription())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(categoryResponse);
    }

    @GetMapping("/{categoryId}")
    public ResponseEntity<CategoryResponse> getCategory(@PathVariable Long categoryId) {
        CategoryDto getCategory = this.categoryService.getCategoryById(categoryId);
        CategoryResponse categoryResponse = CategoryResponse
                .builder()
                .id(getCategory.getId())
                .name(getCategory.getName())
                .description(getCategory.getDescription())
                .build();

        return ResponseEntity.status(HttpStatus.FOUND).body(categoryResponse);
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<CategoryResponse> getCategoryByName(@PathVariable String name) {
        CategoryDto getCategory = this.categoryService.getCategoryByName(name);
        CategoryResponse categoryResponse = CategoryResponse
                .builder()
                .id(getCategory.getId())
                .name(getCategory.getName())
                .description(getCategory.getDescription())
                .build();

        return ResponseEntity.ok(categoryResponse);
    }

    @PutMapping("/{categoryId}")
    public ResponseEntity<CategoryResponse> updateCategory(@PathVariable Long categoryId, @RequestBody CategoryUpdateRequest request) {
        CategoryDto updatedCategory = this.categoryService.updateCategory(categoryId, request);
        CategoryResponse categoryResponse = CategoryResponse
                .builder()
                .id(updatedCategory.getId())
                .name(updatedCategory.getName())
                .description(updatedCategory.getDescription())
                .build();

        return ResponseEntity.ok(categoryResponse);
    }

    @DeleteMapping("/{categoryId}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long categoryId) {
        this.categoryService.deleteCategory(categoryId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/")
    public ResponseEntity<List<CategoryResponse>> getAllCategories() {
        List<CategoryDto> categories = this.categoryService.getAllCategories();
        List<CategoryResponse> categoryResponses = categories.stream()
                .map(cat -> CategoryResponse
                        .builder()
                        .id(cat.getId())
                        .name(cat.getName())
                        .description(cat.getDescription())
                        .build())
                .collect(Collectors.toList());

        return ResponseEntity.ok(categoryResponses);
    }
}
