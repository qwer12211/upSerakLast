package com.example.pw4.dto;

import com.example.pw4.model.Product;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class ProductDto {

    private Long id;

    @NotBlank(message = "Название товара не может быть пустым")
    @Size(max = 200, message = "Название товара не может быть длиннее 200 символов")
    private String productName;

    @Size(max = 2000, message = "Описание товара не может быть длиннее 2000 символов")
    private String productDescription;

    @NotNull(message = "Цена не может быть пустой")
    @DecimalMin(value = "0.0", inclusive = false, message = "Цена должна быть больше 0")
    private BigDecimal price;

    @NotNull(message = "Количество на складе не может быть пустым")
    @Min(value = 0, message = "Количество на складе не может быть отрицательным")
    private Integer stockQuantity;

    private String productImageURL;
    private String model;
    private Boolean isActive = true;

    @NotNull(message = "Категория не может быть пустой")
    private Long categoryId;

    @NotNull(message = "Бренд не может быть пустым")
    private Long brandId;

    private String categoryName;
    private String brandName;

    public ProductDto() {}

    public ProductDto(Long id, String productName, String productDescription, BigDecimal price,
                      Integer stockQuantity, String productImageURL, String model, Boolean isActive,
                      Long categoryId, String categoryName, Long brandId, String brandName) {
        this.id = id;
        this.productName = productName;
        this.productDescription = productDescription;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.productImageURL = productImageURL;
        this.model = model;
        this.isActive = isActive;
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.brandId = brandId;
        this.brandName = brandName;
    }

    public ProductDto(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }

        this.id = product.getId();
        this.productName = product.getProductName();
        this.productDescription = product.getProductDescription();
        this.price = product.getPrice();
        this.stockQuantity = product.getStockQuantity();
        this.productImageURL = product.getProductImageURL();
        this.model = product.getModel();
        this.isActive = product.getIsActive();

        this.categoryId = product.getCategory() != null ? product.getCategory().getId() : null;
        this.brandId = product.getBrand() != null ? product.getBrand().getId() : null;

        this.categoryName = product.getCategory() != null
                ? product.getCategory().getCategoryName()
                : "Без категории";

        this.brandName = product.getBrand() != null
                ? product.getBrand().getBrandName()
                : "Без бренда";
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductDescription() {
        return productDescription;
    }

    public void setProductDescription(String productDescription) {
        this.productDescription = productDescription;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public String getProductImageURL() {
        return productImageURL;
    }

    public void setProductImageURL(String productImageURL) {
        this.productImageURL = productImageURL;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public Long getBrandId() {
        return brandId;
    }

    public void setBrandId(Long brandId) {
        this.brandId = brandId;
    }

    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }
}