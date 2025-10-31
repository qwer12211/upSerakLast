package com.example.pw4.service;

import com.example.pw4.model.User;
import com.example.pw4.dto.UserResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface UserService {
    Page<User> findAll(Pageable pageable);

    Page<User> searchByUsername(String query, Pageable pageable);

    List<User> findAll();

    User findById(Long id);

    User findByUsername(String username);

    void save(User user);

    void update(Long id, User user);

    void delete(Long id);

    void deleteAllByIds(List<Long> ids);
    
    // Новые методы для API
    UserResponseDto getUserById(Long id);
}
