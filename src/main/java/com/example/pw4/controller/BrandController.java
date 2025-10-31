package com.example.pw4.controller;

import com.example.pw4.dto.BrandDto;
import com.example.pw4.service.BrandService;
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
@RequestMapping("/brands")
public class BrandController {

    @Autowired
    private BrandService brandService;

    @GetMapping
    @PreAuthorize("hasAuthority('MANAGER') or hasAuthority('ADMIN')")
    public String listBrands(Model model) {
        List<BrandDto> brands = brandService.getAllBrands();
        model.addAttribute("brands", brands);
        return "brands/list";
    }

    @GetMapping("/form")
    @PreAuthorize("hasAuthority('MANAGER') or hasAuthority('ADMIN')")
    public String showBrandForm(Model model) {
        model.addAttribute("brand", new BrandDto());
        return "brands/form";
    }

    @GetMapping("/form/{id}")
    @PreAuthorize("hasAuthority('MANAGER') or hasAuthority('ADMIN')")
    public String showBrandForm(@PathVariable Long id, Model model) {
        BrandDto brand = brandService.getBrandById(id);
        model.addAttribute("brand", brand);
        return "brands/form";
    }

    @PostMapping("/save")
    @PreAuthorize("hasAuthority('MANAGER') or hasAuthority('ADMIN')")
    public String saveBrand(@Valid @ModelAttribute("brand") BrandDto brandDto, 
                           BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "brands/form";
        }

        try {
            if (brandDto.getId() == null) {
                brandService.createBrand(brandDto);
                redirectAttributes.addFlashAttribute("successMessage", "Бренд успешно создан");
            } else {
                brandService.updateBrand(brandDto.getId(), brandDto);
                redirectAttributes.addFlashAttribute("successMessage", "Бренд успешно обновлен");
            }
            return "redirect:/brands";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при сохранении бренда: " + e.getMessage());
            return "brands/form";
        }
    }

    @PostMapping("/delete/{id}")
    @PreAuthorize("hasAuthority('MANAGER') or hasAuthority('ADMIN')")
    public String deleteBrand(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            brandService.deleteBrand(id);
            redirectAttributes.addFlashAttribute("successMessage", "Бренд успешно удален");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при удалении бренда: " + e.getMessage());
        }
        return "redirect:/brands";
    }

    @GetMapping("/deleted")
    @PreAuthorize("hasAuthority('MANAGER') or hasAuthority('ADMIN')")
    public String listDeletedBrands(Model model) {
        List<BrandDto> brands = brandService.getDeletedBrands();
        model.addAttribute("brands", brands);
        return "brands/deleted";
    }

    @PostMapping("/restore/{id}")
    @PreAuthorize("hasAuthority('MANAGER') or hasAuthority('ADMIN')")
    public String restoreBrand(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            brandService.restoreBrand(id);
            redirectAttributes.addFlashAttribute("successMessage", "Бренд успешно восстановлен");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при восстановлении бренда: " + e.getMessage());
        }
        return "redirect:/brands/deleted";
    }
}
