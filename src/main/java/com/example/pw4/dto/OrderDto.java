package com.example.pw4.dto;

import com.example.pw4.model.OrderStatus;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class OrderDto {
    private Long id;
    private String orderNumber;
    
    @NotNull(message = "Общая сумма заказа не может быть пустой")
    @DecimalMin(value = "0.0", inclusive = false, message = "Общая сумма заказа должна быть больше 0")
    private BigDecimal totalAmount;
    
    private OrderStatus orderStatus;
    
    @NotBlank(message = "Адрес доставки не может быть пустым")
    @Size(max = 500, message = "Адрес доставки не может быть длиннее 500 символов")
    private String shippingAddress;
    
    @NotBlank(message = "Имя клиента не может быть пустым")
    @Size(max = 100, message = "Имя клиента не может быть длиннее 100 символов")
    private String customerName;
    
    @Pattern(regexp = "^[+]?[0-9\\s\\-()]{10,20}$", message = "Некорректный формат телефона")
    private String customerPhone;
    
    @Email(message = "Некорректный формат email")
    private String customerEmail;
    
    @Size(max = 1000, message = "Примечания не могут быть длиннее 1000 символов")
    private String notes;
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long userId;
    private String username;
    private List<OrderItemDto> orderItems;

    public OrderDto() {
    }

    public OrderDto(Long id, String orderNumber, BigDecimal totalAmount, OrderStatus orderStatus, 
                   String shippingAddress, String customerName, String customerPhone, String customerEmail, 
                   String notes, LocalDateTime createdAt, LocalDateTime updatedAt, Long userId, String username) {
        this.id = id;
        this.orderNumber = orderNumber;
        this.totalAmount = totalAmount;
        this.orderStatus = orderStatus;
        this.shippingAddress = shippingAddress;
        this.customerName = customerName;
        this.customerPhone = customerPhone;
        this.customerEmail = customerEmail;
        this.notes = notes;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.userId = userId;
        this.username = username;
    }

    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public void setShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public List<OrderItemDto> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderItemDto> orderItems) {
        this.orderItems = orderItems;
    }

    // Вспомогательный метод для получения пользователя (для совместимости с шаблонами)
    public UserDto getUser() {
        if (userId != null && username != null) {
            UserDto user = new UserDto();
            user.setId(userId);
            user.setUsername(username);
            return user;
        }
        return null;
    }
}
