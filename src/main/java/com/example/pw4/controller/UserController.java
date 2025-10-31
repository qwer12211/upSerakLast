package com.example.pw4.controller;

import com.example.pw4.model.Role;
import com.example.pw4.model.User;
import com.example.pw4.repository.RoleRepository;
import com.example.pw4.service.UserService;
import com.example.pw4.service.PasswordService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/users")
public class UserController {
    private final UserService userService;
    private final RoleRepository roleRepository;
    private final PasswordService passwordService;

    public UserController(UserService userService, RoleRepository roleRepository, PasswordService passwordService) {
        this.userService = userService;
        this.roleRepository = roleRepository;
        this.passwordService = passwordService;
    }


    @GetMapping
    public String listUsers(Model model,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String query) {
        Pageable pageable = PageRequest.of(page, size);
        var usersPage = (query != null && !query.isEmpty()) ? userService.searchByUsername(query, pageable)
                : userService.findAll(pageable);
        model.addAttribute("users", usersPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", usersPage.getTotalPages());
        model.addAttribute("query", query);
        return "users/list";
    }

    // CREATE
    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("roles", roleRepository.findAll());
        return "users/form";
    }

    @PostMapping("/create")
    public String createUser(@ModelAttribute User user,
            @RequestParam Long roleId,
            @RequestParam(required = false) String password) {
        Role role = roleRepository.findById(roleId).orElseThrow();
        user.setRole(role);

        if (password != null && !password.isEmpty()) {
            user.setPasswordHash(passwordService.encode(password));
        }
        userService.save(user);
        return "redirect:/users";
    }

    // UPDATE
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("user", userService.findById(id));
        model.addAttribute("roles", roleRepository.findAll());
        return "users/form";
    }

    @PostMapping("/edit/{id}")
    public String updateUser(@PathVariable Long id,
            @ModelAttribute User user,
            @RequestParam Long roleId,
            @RequestParam(required = false) String password) {
        Role role = roleRepository.findById(roleId).orElseThrow();
        user.setRole(role);

        if (password != null && !password.isEmpty()) {
            user.setPasswordHash(passwordService.encode(password));
        }

        userService.update(id, user);
        return "redirect:/users";
    }

    // Множественное логическое/физическое удаление
    @PostMapping("/delete-multiple")
    public String deleteMultiple(@RequestParam(required = false) List<Long> ids,
            @RequestParam String action) {
        if (ids != null) {
            userService.deleteAllByIds(ids);
        }
        return "redirect:/users";
    }

    // Удалить одного
    @PostMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.delete(id);
        return "redirect:/users";
    }
}
