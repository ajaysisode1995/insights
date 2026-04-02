package com.ajay.insights.service;

import com.ajay.insights.dto.CategoryDto;
import com.ajay.insights.exception.CategoryAlreadyExistsException;
import com.ajay.insights.request.CategoryCreateRequest;
import com.ajay.insights.request.CategoryUpdateRequest;

import java.util.List;

public interface CategoryService {
    CategoryDto createCategory(CategoryCreateRequest request) throws CategoryAlreadyExistsException;
    CategoryDto getCategoryById(Long id);
    CategoryDto getCategoryByName(String name);
    CategoryDto updateCategory(Long id, CategoryUpdateRequest request);
    void deleteCategory(Long id);
    List<CategoryDto> getAllCategories();
}
