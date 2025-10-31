package com.example.pw4.controller;

import com.example.pw4.model.Category;
import com.example.pw4.model.Brand;
import com.example.pw4.model.Role;
import com.example.pw4.repository.CategoryRepository;
import com.example.pw4.repository.BrandRepository;
import com.example.pw4.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/init")
@PreAuthorize("hasAuthority('ADMIN')")
public class InitController {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private BrandRepository brandRepository;

    @Autowired
    private RoleRepository roleRepository;

    @GetMapping("/data")
    public String initData() {
        // Инициализация ролей
        if (roleRepository.count() == 0) {
            Role adminRole = new Role();
            adminRole.setRoleName("ADMIN");
            roleRepository.save(adminRole);

            Role managerRole = new Role();
            managerRole.setRoleName("MANAGER");
            roleRepository.save(managerRole);

            Role userRole = new Role();
            userRole.setRoleName("USER");
            roleRepository.save(userRole);
        }

        // Инициализация категорий
        if (categoryRepository.count() == 0) {
            Category category1 = new Category();
            category1.setCategoryName("Холодильники");
            category1.setCategoryDescription("Бытовые холодильники и морозильники");
            categoryRepository.save(category1);

            Category category2 = new Category();
            category2.setCategoryName("Стиральные машины");
            category2.setCategoryDescription("Автоматические стиральные машины");
            categoryRepository.save(category2);

            Category category3 = new Category();
            category3.setCategoryName("Микроволновые печи");
            category3.setCategoryDescription("Микроволновки для быстрого разогрева");
            categoryRepository.save(category3);
        }

        // Инициализация брендов
        if (brandRepository.count() == 0) {
            Brand brand1 = new Brand();
            brand1.setBrandName("Samsung");
            brand1.setBrandDescription("Южнокорейская компания электроники");
            brand1.setCountry("Южная Корея");
            brandRepository.save(brand1);

            Brand brand2 = new Brand();
            brand2.setBrandName("LG");
            brand2.setBrandDescription("Южнокорейская компания бытовой техники");
            brand2.setCountry("Южная Корея");
            brandRepository.save(brand2);

            Brand brand3 = new Brand();
            brand3.setBrandName("Bosch");
            brand3.setBrandDescription("Немецкая компания бытовой техники");
            brand3.setCountry("Германия");
            brandRepository.save(brand3);
        }

        return "redirect:/dashboard?init=success";
    }
}
