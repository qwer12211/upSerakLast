package com.example.pw4.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class OrderItemDto {
    private Long id;
    
    @NotNull(message = "Количество не может быть пустым")
    @Min(value = 1, message = "Количество должно быть больше 0")
    private Integer quantity;
    
    @NotNull(message = "Цена за единицу не может быть пустой")
    @DecimalMin(value = "0.0", inclusive = false, message = "Цена за единицу должна быть больше 0")
    private BigDecimal unitPrice;
    
    @NotNull(message = "Общая цена не может быть пустой")
    @DecimalMin(value = "0.0", inclusive = false, message = "Общая цена должна быть больше 0")
    private BigDecimal totalPrice;
    
    private Long orderId;
    private Long productId;
    private String productName;
    private String productImageURL;

    public OrderItemDto() {
    }

    public OrderItemDto(Long id, Integer quantity, BigDecimal unitPrice, BigDecimal totalPrice, 
                       Long orderId, Long productId, String productName, String productImageURL) {
        this.id = id;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.totalPrice = totalPrice;
        this.orderId = orderId;
        this.productId = productId;
        this.productName = productName;
        this.productImageURL = productImageURL;
    }

    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductImageURL() {
        return productImageURL;
    }

    public void setProductImageURL(String productImageURL) {
        this.productImageURL = productImageURL;
    }
}
