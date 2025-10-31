package com.example.pw4.model;

public enum OrderStatus {
    PENDING("В ожидании"),
    CONFIRMED("Подтвержден"),
    PROCESSING("В обработке"),
    SHIPPED("Отправлен"),
    DELIVERED("Доставлен"),
    CANCELLED("Отменен"),
    RETURNED("Возвращен");

    private final String displayName;

    OrderStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
