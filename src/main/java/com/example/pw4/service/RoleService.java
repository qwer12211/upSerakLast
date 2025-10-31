package com.example.pw4.service;

import com.example.pw4.model.Role;
import com.example.pw4.dto.RoleResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface RoleService {
    Page<Role> findAll(Pageable pageable);

    Role findById(Long id);

    void save(Role role);

    void update(Long id, Role role);

    void delete(Long id);
    
    // Новые методы для API
    RoleResponseDto getRoleById(Long id);
}
