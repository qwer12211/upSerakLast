package com.example.pw4.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RoleDto {

    @NotBlank(message = "Название роли не может быть пустым")
    @Size(min = 2, max = 20, message = "Название роли должно содержать от 2 до 20 символов")
    private String roleName;

    // Конструкторы
    public RoleDto() {
    }

    public RoleDto(String roleName) {
        this.roleName = roleName;
    }

    // Геттеры и сеттеры
    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }
}
