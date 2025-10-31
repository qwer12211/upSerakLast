package com.example.pw4.controller;

import com.example.pw4.model.Role;
import com.example.pw4.model.User;
import com.example.pw4.repository.RoleRepository;
import com.example.pw4.repository.UserRepository;
import com.example.pw4.service.PasswordService;
import com.example.pw4.service.ValidationService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Optional;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordService passwordService;

    @Autowired
    private ValidationService validationService;

    // Страница входа
    @GetMapping("/login")
    public String loginPage(Model model) {
        model.addAttribute("user", new User());
        return "auth/login";
    }

    // Обработка успешного входа (вызывается Spring Security)
    @GetMapping("/login-success")
    public String loginSuccess(HttpServletRequest request, Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated()
                && !(auth instanceof org.springframework.security.authentication.AnonymousAuthenticationToken)) {
            String username = auth.getName();
            Optional<User> userOpt = userRepository.findByUsername(username);
            if (userOpt.isPresent()) {
                User user = userOpt.get();

                // Обновляем время последнего входа
                user.setLastLogin(LocalDateTime.now());
                userRepository.save(user);

                // Создаем сессию
                HttpSession session = request.getSession(true);
                session.setAttribute("user", user);
                session.setMaxInactiveInterval(15 * 60); // 15 минут
                
                // Редиректим в зависимости от роли
                if (user.getRole().getRoleName().equals("ADMIN") || user.getRole().getRoleName().equals("MANAGER")) {
                    return "redirect:/dashboard";
                } else {
                    return "redirect:/";
                }
            }
        }
        return "redirect:/";
    }

    // Страница регистрации
    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("user", new User());
        return "auth/register";
    }

    // Обработка регистрации
    @PostMapping("/register")
    public String register(@Valid @ModelAttribute User user,
            BindingResult bindingResult,
            @RequestParam String confirmPassword,
            Model model) {

        // Проверка валидации
        if (bindingResult.hasErrors()) {
            return "auth/register";
        }

        // Проверка совпадения паролей
        if (!user.getPasswordHash().equals(confirmPassword)) {
            model.addAttribute("error", "Пароли не совпадают");
            return "auth/register";
        }

        // Валидация пароля
        String passwordValidation = validationService.validatePassword(user.getPasswordHash());
        if (passwordValidation != null) {
            model.addAttribute("error", passwordValidation);
            return "auth/register";
        }

        // Проверка уникальности username и email
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            model.addAttribute("error", "Пользователь с таким именем уже существует");
            return "auth/register";
        }

        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            model.addAttribute("error", "Пользователь с таким email уже существует");
            return "auth/register";
        }

        try {
            // Получаем роль по умолчанию (USER)
            Role defaultRole = roleRepository.findByRoleName("USER")
                    .orElseThrow(() -> new RuntimeException("Роль USER не найдена"));

            // Хешируем пароль
            String hashedPassword = passwordService.encode(user.getPasswordHash());
            user.setPasswordHash(hashedPassword);
            user.setRole(defaultRole);
            user.setCreatedAt(LocalDateTime.now());

            userRepository.save(user);
            return "redirect:/login?success=true";
        } catch (Exception e) {
            model.addAttribute("error", "Ошибка регистрации: " + e.getMessage());
            return "auth/register";
        }
    }

    // Выход
    @PostMapping("/logout")
    public String logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        SecurityContextHolder.clearContext();
        return "redirect:/login?logout=true";
    }

    // Главная страница после входа
    @GetMapping("/dashboard")
    public String dashboard(Model model, HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            return "redirect:/login";
        }

        User user = (User) session.getAttribute("user");
        model.addAttribute("user", user);
        return "dashboard";
    }
}
