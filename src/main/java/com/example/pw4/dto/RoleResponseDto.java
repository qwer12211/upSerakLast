package com.example.pw4.dto;

public class RoleResponseDto {
    private Long id;
    private String roleName;

    // Конструкторы
    public RoleResponseDto() {
    }

    public RoleResponseDto(Long id, String roleName) {
        this.id = id;
        this.roleName = roleName;
    }

    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }
}
