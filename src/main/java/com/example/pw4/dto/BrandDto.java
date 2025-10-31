package com.example.pw4.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

public class BrandDto {
    private Long id;
    
    @NotBlank(message = "Название бренда не может быть пустым")
    @Size(max = 100, message = "Название бренда не может быть длиннее 100 символов")
    private String brandName;
    
    @Size(max = 1000, message = "Описание бренда не может быть длиннее 1000 символов")
    private String brandDescription;
    
    private String country;
    
    private LocalDateTime createdAt;

    public BrandDto() {
    }

    public BrandDto(Long id, String brandName, String brandDescription, String country, LocalDateTime createdAt) {
        this.id = id;
        this.brandName = brandName;
        this.brandDescription = brandDescription;
        this.country = country;
        this.createdAt = createdAt;
    }

    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    public String getBrandDescription() {
        return brandDescription;
    }

    public void setBrandDescription(String brandDescription) {
        this.brandDescription = brandDescription;
    }

    

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
