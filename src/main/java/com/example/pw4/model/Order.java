package com.example.pw4.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "orderid")
    private Long id;

    @Column(name = "ordernumber", nullable = false, unique = true, length = 50)
    private String orderNumber;

    @Column(name = "totalamount", nullable = false, precision = 10, scale = 2)
    @NotNull(message = "Общая сумма заказа не может быть пустой")
    @DecimalMin(value = "0.0", inclusive = false, message = "Общая сумма заказа должна быть больше 0")
    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "orderstatus", nullable = false, length = 20)
    private OrderStatus orderStatus = OrderStatus.PENDING;

    @Column(name = "shippingaddress", nullable = false, length = 500)
    @NotBlank(message = "Адрес доставки не может быть пустым")
    @Size(max = 500, message = "Адрес доставки не может быть длиннее 500 символов")
    private String shippingAddress;

    @Column(name = "customername", nullable = false, length = 100)
    @NotBlank(message = "Имя клиента не может быть пустым")
    @Size(max = 100, message = "Имя клиента не может быть длиннее 100 символов")
    private String customerName;

    @Column(name = "customerphone", length = 20)
    @Pattern(regexp = "^[+]?[0-9\\s\\-()]{10,20}$", message = "Некорректный формат телефона")
    private String customerPhone;

    @Column(name = "customeremail", length = 100)
    @Email(message = "Некорректный формат email")
    private String customerEmail;

    @Column(name = "notes", columnDefinition = "TEXT")
    @Size(max = 1000, message = "Примечания не могут быть длиннее 1000 символов")
    private String notes;

    @Column(name = "createdat", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updatedat")
    private LocalDateTime updatedAt;

    @Column(name = "deleted", nullable = false)
    private Boolean deleted = false;

    @ManyToOne
    @JoinColumn(name = "iduser", nullable = false)
    private User user;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<OrderItem> orderItems = new HashSet<>();

    public Order() {
    }

    public Order(String orderNumber, BigDecimal totalAmount, String shippingAddress, String customerName, User user) {
        this.orderNumber = orderNumber;
        this.totalAmount = totalAmount;
        this.shippingAddress = shippingAddress;
        this.customerName = customerName;
        this.user = user;
        this.createdAt = LocalDateTime.now();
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

    public Boolean getDeleted() {
        return deleted;
    }

    public void setDeleted(Boolean deleted) {
        this.deleted = deleted;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Set<OrderItem> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(Set<OrderItem> orderItems) {
        this.orderItems = orderItems;
    }
}
