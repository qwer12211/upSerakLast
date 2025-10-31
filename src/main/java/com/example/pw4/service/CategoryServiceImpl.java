package com.example.pw4.service;

import com.example.pw4.dto.CategoryDto;
import com.example.pw4.model.Category;
import com.example.pw4.repository.CategoryRepository;
import com.example.pw4.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    @Transactional(readOnly = true)
    public List<CategoryDto> getAllCategories() {
        return categoryRepository.findByDeletedFalse().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public CategoryDto getCategoryById(Long id) {
        Category category = categoryRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Категория не найдена с id: " + id));
        return convertToDto(category);
    }

    @Override
    public CategoryDto createCategory(CategoryDto categoryDto) {
        Category category = convertToEntity(categoryDto);
        category = categoryRepository.save(category);
        return convertToDto(category);
    }

    @Override
    public CategoryDto updateCategory(Long id, CategoryDto categoryDto) {
        Category existingCategory = categoryRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Категория не найдена с id: " + id));
        
        existingCategory.setCategoryName(categoryDto.getCategoryName());
        existingCategory.setCategoryDescription(categoryDto.getCategoryDescription());
        
        Category updatedCategory = categoryRepository.save(existingCategory);
        return convertToDto(updatedCategory);
    }

    @Override
    public void deleteCategory(Long id) {
        Category category = categoryRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Категория не найдена с id: " + id));
        category.setDeleted(true);
        categoryRepository.save(category);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoryDto> getDeletedCategories() {
        return categoryRepository.findAll().stream()
                .filter(category -> category.getDeleted())
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public void restoreCategory(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Категория не найдена с id: " + id));
        category.setDeleted(false);
        categoryRepository.save(category);
    }

    private CategoryDto convertToDto(Category category) {
        return new CategoryDto(
                category.getId(),
                category.getCategoryName(),
                category.getCategoryDescription(),
                category.getCreatedAt()
        );
    }

    private Category convertToEntity(CategoryDto categoryDto) {
        Category category = new Category();
        category.setCategoryName(categoryDto.getCategoryName());
        category.setCategoryDescription(categoryDto.getCategoryDescription());
        if (categoryDto.getCreatedAt() != null) {
            category.setCreatedAt(categoryDto.getCreatedAt());
        }
        return category;
    }
}
