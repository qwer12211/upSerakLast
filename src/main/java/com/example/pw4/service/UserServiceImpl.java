package com.example.pw4.service;

import com.example.pw4.model.User;
import com.example.pw4.dto.UserResponseDto;
import com.example.pw4.dto.RoleResponseDto;
import com.example.pw4.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepo;

    public UserServiceImpl(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public Page<User> findAll(Pageable pageable) {
        return userRepo.findAll(pageable);
    }

    @Override
    public List<User> findAll() {
        return userRepo.findAll();
    }

    @Override
    public Page<User> searchByUsername(String query, Pageable pageable) {
        return userRepo.findByUsernameContainingIgnoreCase(query, pageable);
    }

    @Override
    public User findById(Long id) {
        return userRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + id));
    }

    @Override
    public User findByUsername(String username) {
        return userRepo.findByUsername(username).orElse(null);
    }

    @Override
    public void save(User user) {
        userRepo.save(user);
    }

    @Override
    public void update(Long id, User update) {
        User user = findById(id);
        user.setUsername(update.getUsername());
        user.setEmail(update.getEmail());
        user.setRole(update.getRole());
        userRepo.save(user);
    }

    @Override
    public void delete(Long id) {
        userRepo.deleteById(id);
    }

    @Override
    public void deleteAllByIds(List<Long> ids) {
        userRepo.deleteAllById(ids);
    }
    
    @Override
    public UserResponseDto getUserById(Long id) {
        User user = findById(id);
        UserResponseDto dto = new UserResponseDto();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setCreatedAt(user.getCreatedAt());
        dto.setLastLogin(user.getLastLogin());
        
        if (user.getRole() != null) {
            RoleResponseDto roleDto = new RoleResponseDto();
            roleDto.setId(user.getRole().getId());
            roleDto.setRoleName(user.getRole().getRoleName());
            dto.setRole(roleDto);
        }
        
        return dto;
    }
}
