package com.ajay.insights.service.impl;

import com.ajay.insights.dto.CategoryDto;
import com.ajay.insights.entity.Category;
import com.ajay.insights.exception.CategoryAlreadyExistsException;
import com.ajay.insights.exception.ResourceNotFoundException;
import com.ajay.insights.mapper.GenericMapper;
import com.ajay.insights.repo.CategoryRepo;
import com.ajay.insights.request.CategoryCreateRequest;
import com.ajay.insights.request.CategoryUpdateRequest;
import com.ajay.insights.service.CategoryService;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepo  categoryRepo;
    private final GenericMapper mapper;

    public CategoryServiceImpl(CategoryRepo categoryRepo, GenericMapper mapper) {
        this.categoryRepo = categoryRepo;
        this.mapper = mapper;
    }

    @Override
    public CategoryDto createCategory(CategoryCreateRequest request)  {
        if(categoryRepo.existsByName(request.getName())){
            try {
                throw new CategoryAlreadyExistsException("Category is already exist with  CatName::",request.getName());
            } catch (CategoryAlreadyExistsException e) {
                throw new RuntimeException(e);
            }
        }

        com.ajay.insights.entity.Category categorySave =Category.builder()
                .name(request.getName())
                .description(request.getDescription())
                .build();

        Category catSaved=this.categoryRepo.save(categorySave);

        return this.mapper.convertToDto(catSaved,CategoryDto.class);
    }

    @Override
    public CategoryDto getCategoryById(Long id) {
          com.ajay.insights.entity.Category catFromDB =this.categoryRepo.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Category","CATEGORY_ID",id));
//                .map(cat->this.mapper.convertToDto(cat,CategoryDto.class));
        return this.mapper.convertToDto(catFromDB,CategoryDto.class);
    }

    @Override
    public CategoryDto getCategoryByName(String name) {
        return this.categoryRepo
                .findByName(name)
                .map(cat-> this.mapper.convertToDto(cat,CategoryDto.class))
                .orElseThrow(()->new RuntimeException("Category not dou"));
    }

    @Override
    public CategoryDto updateCategory(Long id, CategoryUpdateRequest request) {
        com.ajay.insights.entity.Category catFromDB =this.categoryRepo.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Category","CATEGORY_ID",id));

        if(request.getName() != null && !request.getName().equals(catFromDB.getName())){
            if(categoryRepo.existsByName(request.getName())){
                try {
                    throw new CategoryAlreadyExistsException("Category is already exist with  CatName::",request.getName());
                } catch (CategoryAlreadyExistsException e) {
                    throw new RuntimeException(e);
                }
            }
            catFromDB.setName(request.getName());
        }

        if(request.getDescription() != null){
            catFromDB.setDescription(request.getDescription());
        }
        com.ajay.insights.entity.Category updated=this.categoryRepo.save(catFromDB);
        return this.mapper.convertToDto(updated,CategoryDto.class);
    }

    @Override
    public void deleteCategory(Long id) {
        com.ajay.insights.entity.Category catFromDB =this.categoryRepo.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Category","CATEGORY_ID",id));
        if(!catFromDB.getPosts().isEmpty()){
            throw  new RuntimeException("Can not delete category with associated posts");
        }
        categoryRepo.delete(catFromDB);
    }

    @Override
    public List<CategoryDto> getAllCategories() {
        return this.categoryRepo.findAll().stream()
                .map(c -> this.mapper.convertToDto(c,CategoryDto.class))
                .toList();
    }
}
