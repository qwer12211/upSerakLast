package com.example.pw4.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
@Table(name = "order_item")
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "orderitemid")
    private Long id;

    @Column(name = "quantity", nullable = false)
    @NotNull(message = "Количество не может быть пустым")
    @Min(value = 1, message = "Количество должно быть больше 0")
    private Integer quantity;

    @Column(name = "unitprice", nullable = false, precision = 10, scale = 2)
    @NotNull(message = "Цена за единицу не может быть пустой")
    @DecimalMin(value = "0.0", inclusive = false, message = "Цена за единицу должна быть больше 0")
    private BigDecimal unitPrice;

    @Column(name = "totalprice", nullable = false, precision = 10, scale = 2)
    @NotNull(message = "Общая цена не может быть пустой")
    @DecimalMin(value = "0.0", inclusive = false, message = "Общая цена должна быть больше 0")
    private BigDecimal totalPrice;

    @ManyToOne
    @JoinColumn(name = "idorder", nullable = false)
    private Order order;

    @ManyToOne
    @JoinColumn(name = "idproduct", nullable = false)
    private Product product;

    public OrderItem() {
    }

    public OrderItem(Integer quantity, BigDecimal unitPrice, Order order, Product product) {
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.order = order;
        this.product = product;
        this.totalPrice = unitPrice.multiply(BigDecimal.valueOf(quantity));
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
        if (unitPrice != null) {
            this.totalPrice = unitPrice.multiply(BigDecimal.valueOf(quantity));
        }
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
        if (quantity != null) {
            this.totalPrice = unitPrice.multiply(BigDecimal.valueOf(quantity));
        }
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }
}
