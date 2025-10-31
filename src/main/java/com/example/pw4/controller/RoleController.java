package com.example.pw4.controller;

import com.example.pw4.model.Role;
import com.example.pw4.repository.RoleRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/roles")
public class RoleController {
    private final RoleRepository roleRepository;

    public RoleController(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    // Список ролей с пагинацией
    @GetMapping
    public String listRoles(Model model,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        var rolesPage = roleRepository.findAll(pageable);
        model.addAttribute("roles", rolesPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", rolesPage.getTotalPages());
        return "roles/list";
    }

    // CREATE
    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("role", new Role());
        return "roles/form";
    }

    @PostMapping("/create")
    public String createRole(@ModelAttribute Role role) {
        roleRepository.save(role);
        return "redirect:/roles";
    }

    // UPDATE
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("role", roleRepository.findById(id).orElseThrow());
        return "roles/form";
    }

    @PostMapping("/edit/{id}")
    public String updateRole(@PathVariable Long id, @ModelAttribute Role role) {
        Role existing = roleRepository.findById(id).orElseThrow();
        existing.setRoleName(role.getRoleName());
        roleRepository.save(existing);
        return "redirect:/roles";
    }

    // DELETE
    @PostMapping("/delete/{id}")
    public String deleteRole(@PathVariable Long id) {
        roleRepository.deleteById(id);
        return "redirect:/roles";
    }

    // Множественное удаление
    @PostMapping("/delete-multiple")
    public String deleteMultiple(@RequestParam(required = false) List<Long> ids) {
        if (ids != null) {
            roleRepository.deleteAllById(ids);
        }
        return "redirect:/roles";
    }
}
