package com.example.pw4.controller;

import com.example.pw4.dto.ProductDto;
import com.example.pw4.dto.CategoryDto;
import com.example.pw4.dto.BrandDto;
import com.example.pw4.service.ProductService;
import com.example.pw4.service.CategoryService;
import com.example.pw4.service.BrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/catalog")
public class CatalogController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private BrandService brandService;

    @GetMapping
    public String catalog(Model model,
                         @RequestParam(required = false) Long categoryId,
                         @RequestParam(required = false) Long brandId,
                         @RequestParam(required = false) String search) {
        
        List<ProductDto> products;
        
        if (search != null && !search.trim().isEmpty()) {
            products = productService.searchProducts(search);
        } else if (categoryId != null) {
            products = productService.getProductsByCategory(categoryId);
        } else if (brandId != null) {
            products = productService.getProductsByBrand(brandId);
        } else {
            products = productService.getAllProducts();
        }
        
        List<CategoryDto> categories = categoryService.getAllCategories();
        List<BrandDto> brands = brandService.getAllBrands();
        
        model.addAttribute("products", products);
        model.addAttribute("categories", categories);
        model.addAttribute("brands", brands);
        model.addAttribute("selectedCategoryId", categoryId);
        model.addAttribute("selectedBrandId", brandId);
        model.addAttribute("searchQuery", search);
        
        return "catalog";
    }

    @GetMapping("/product/{id}")
    public String productDetails(@PathVariable Long id, Model model) {
        ProductDto product = productService.getProductById(id);
        model.addAttribute("product", product);
        return "product-details";
    }
}
