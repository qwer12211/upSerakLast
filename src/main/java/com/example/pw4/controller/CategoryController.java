package com.example.pw4.controller;

import com.example.pw4.dto.CategoryDto;
import com.example.pw4.model.Category;
import com.example.pw4.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;

@Controller
@RequestMapping("/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping
    @PreAuthorize("hasAuthority('MANAGER') or hasAuthority('ADMIN')")
    public String listCategories(Model model) {
        List<CategoryDto> categories = categoryService.getAllCategories();
        model.addAttribute("categories", categories);
        return "categories/list";
    }

    @GetMapping("/form")
    @PreAuthorize("hasAuthority('MANAGER') or hasAuthority('ADMIN')")
    public String showCategoryForm(Model model) {
        model.addAttribute("category", new CategoryDto());
        return "categories/form";
    }

    @GetMapping("/form/{id}")
    @PreAuthorize("hasAuthority('MANAGER') or hasAuthority('ADMIN')")
    public String showCategoryForm(@PathVariable Long id, Model model) {
        CategoryDto category = categoryService.getCategoryById(id);
        model.addAttribute("category", category);
        return "categories/form";
    }

    @PostMapping("/save")
    @PreAuthorize("hasAuthority('MANAGER') or hasAuthority('ADMIN')")
    public String saveCategory(@Valid @ModelAttribute("category") CategoryDto categoryDto, 
                              BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "categories/form";
        }

        try {
            if (categoryDto.getId() == null) {
                categoryService.createCategory(categoryDto);
                redirectAttributes.addFlashAttribute("successMessage", "Категория успешно создана");
            } else {
                categoryService.updateCategory(categoryDto.getId(), categoryDto);
                redirectAttributes.addFlashAttribute("successMessage", "Категория успешно обновлена");
            }
            return "redirect:/categories";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при сохранении категории: " + e.getMessage());
            return "categories/form";
        }
    }

    @PostMapping("/delete/{id}")
    @PreAuthorize("hasAuthority('MANAGER') or hasAuthority('ADMIN')")
    public String deleteCategory(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            categoryService.deleteCategory(id);
            redirectAttributes.addFlashAttribute("successMessage", "Категория успешно удалена");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при удалении категории: " + e.getMessage());
        }
        return "redirect:/categories";
    }

    @GetMapping("/deleted")
    @PreAuthorize("hasAuthority('MANAGER') or hasAuthority('ADMIN')")
    public String listDeletedCategories(Model model) {
        List<CategoryDto> categories = categoryService.getDeletedCategories();
        model.addAttribute("categories", categories);
        return "categories/deleted";
    }

    @PostMapping("/restore/{id}")
    @PreAuthorize("hasAuthority('MANAGER') or hasAuthority('ADMIN')")
    public String restoreCategory(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            categoryService.restoreCategory(id);
            redirectAttributes.addFlashAttribute("successMessage", "Категория успешно восстановлена");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при восстановлении категории: " + e.getMessage());
        }
        return "redirect:/categories/deleted";
    }
}
