package com.example.pw4.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

public class CategoryDto {
    private Long id;
    
    @NotBlank(message = "Название категории не может быть пустым")
    @Size(max = 100, message = "Название категории не может быть длиннее 100 символов")
    private String categoryName;
    
    @Size(max = 1000, message = "Описание категории не может быть длиннее 1000 символов")
    private String categoryDescription;
    
    private LocalDateTime createdAt;

    public CategoryDto() {
    }

    public CategoryDto(Long id, String categoryName, String categoryDescription, LocalDateTime createdAt) {
        this.id = id;
        this.categoryName = categoryName;
        this.categoryDescription = categoryDescription;
        this.createdAt = createdAt;
    }

    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getCategoryDescription() {
        return categoryDescription;
    }

    public void setCategoryDescription(String categoryDescription) {
        this.categoryDescription = categoryDescription;
    }

    

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
