package com.example.pw4.service;

import com.example.pw4.model.Role;
import com.example.pw4.dto.RoleResponseDto;
import com.example.pw4.repository.RoleRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    public RoleServiceImpl(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public Page<Role> findAll(Pageable pageable) {
        return roleRepository.findAll(pageable);
    }

    @Override
    public Role findById(Long id) {
        return roleRepository.findById(id).orElse(null);
    }

    @Override
    public void save(Role role) {
        roleRepository.save(role);
    }

    @Override
    public void update(Long id, Role role) {
        Role existingRole = roleRepository.findById(id).orElse(null);
        if (existingRole != null) {
            existingRole.setRoleName(role.getRoleName());
            roleRepository.save(existingRole);
        }
    }

    @Override
    public void delete(Long id) {
        roleRepository.deleteById(id);
    }
    
    @Override
    public RoleResponseDto getRoleById(Long id) {
        Role role = findById(id);
        if (role == null) {
            return null;
        }
        
        RoleResponseDto dto = new RoleResponseDto();
        dto.setId(role.getId());
        dto.setRoleName(role.getRoleName());
        return dto;
    }
}
