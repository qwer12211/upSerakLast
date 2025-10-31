package com.example.pw4.controller;

import com.example.pw4.dto.ProductDto;
import com.example.pw4.dto.CategoryDto;
import com.example.pw4.dto.BrandDto;
import com.example.pw4.service.ProductService;
import com.example.pw4.service.CategoryService;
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
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private BrandService brandService;

    @GetMapping
    public String listProducts(Model model) {
        List<ProductDto> products = productService.getAllProducts();
        model.addAttribute("products", products);
        return "products/list";
    }

    @GetMapping("/form")
    @PreAuthorize("hasAuthority('MANAGER') or hasAuthority('ADMIN')")
    public String showProductForm(Model model) {
        model.addAttribute("product", new ProductDto());
        List<CategoryDto> categories = categoryService.getAllCategories();
        List<BrandDto> brands = brandService.getAllBrands();
        model.addAttribute("categories", categories);
        model.addAttribute("brands", brands);
        return "products/form";
    }

    @GetMapping("/form/{id}")
    @PreAuthorize("hasAuthority('MANAGER') or hasAuthority('ADMIN')")
    public String showProductForm(@PathVariable Long id, Model model) {
        ProductDto product = productService.getProductById(id);
        model.addAttribute("product", product);
        List<CategoryDto> categories = categoryService.getAllCategories();
        List<BrandDto> brands = brandService.getAllBrands();
        model.addAttribute("categories", categories);
        model.addAttribute("brands", brands);
        return "products/form";
    }

    @PostMapping("/save")
    @PreAuthorize("hasAuthority('MANAGER') or hasAuthority('ADMIN')")
    public String saveProduct(@Valid @ModelAttribute("product") ProductDto productDto, 
                             BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "products/form";
        }

        try {
            if (productDto.getId() == null) {
                productService.createProduct(productDto);
                redirectAttributes.addFlashAttribute("successMessage", "Товар успешно создан");
            } else {
                productService.updateProduct(productDto.getId(), productDto);
                redirectAttributes.addFlashAttribute("successMessage", "Товар успешно обновлен");
            }
            return "redirect:/products";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при сохранении товара: " + e.getMessage());
            return "products/form";
        }
    }

    @PostMapping("/delete/{id}")
    @PreAuthorize("hasAuthority('MANAGER') or hasAuthority('ADMIN')")
    public String deleteProduct(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            productService.deleteProduct(id);
            redirectAttributes.addFlashAttribute("successMessage", "Товар успешно удален");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при удалении товара: " + e.getMessage());
        }
        return "redirect:/products";
    }

    @GetMapping("/deleted")
    @PreAuthorize("hasAuthority('MANAGER') or hasAuthority('ADMIN')")
    public String listDeletedProducts(Model model) {
        List<ProductDto> products = productService.getDeletedProducts();
        model.addAttribute("products", products);
        return "products/deleted";
    }

    @PostMapping("/restore/{id}")
    @PreAuthorize("hasAuthority('MANAGER') or hasAuthority('ADMIN')")
    public String restoreProduct(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            productService.restoreProduct(id);
            redirectAttributes.addFlashAttribute("successMessage", "Товар успешно восстановлен");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при восстановлении товара: " + e.getMessage());
        }
        return "redirect:/products/deleted";
    }
}
