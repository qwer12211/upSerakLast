package com.example.pw4.service;

import com.example.pw4.model.Role;
import com.example.pw4.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

@Service
public class DataInitializationService implements CommandLineRunner {

    @Autowired
    private RoleRepository roleRepository;

    @Override
    public void run(String... args) throws Exception {
        // Инициализация ролей при запуске приложения
        if (roleRepository.count() == 0) {
            Role userRole = new Role("USER");
            Role managerRole = new Role("MANAGER");
            Role adminRole = new Role("ADMIN");

            roleRepository.save(userRole);
            roleRepository.save(managerRole);
            roleRepository.save(adminRole);

            System.out.println("Роли инициализированы: USER, MANAGER, ADMIN");
        }
    }
}
