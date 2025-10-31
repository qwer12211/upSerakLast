package com.example.pw4.controller;

import com.example.pw4.model.Cart;
import com.example.pw4.repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/carts")
@PreAuthorize("hasAuthority('ADMIN')")
public class CartAdminController {

    @Autowired
    private CartRepository cartRepository;

    @GetMapping
    public String list(Model model) {
        List<Cart> carts = cartRepository.findAll().stream().filter(c -> c.getDeleted() == Boolean.FALSE).toList();
        model.addAttribute("carts", carts);
        return "carts/list";
    }

    @GetMapping("/deleted")
    public String deleted(Model model) {
        List<Cart> carts = cartRepository.findAll().stream().filter(c -> c.getDeleted() == Boolean.TRUE).toList();
        model.addAttribute("carts", carts);
        return "carts/deleted";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        cartRepository.findById(id).ifPresent(c -> { c.setDeleted(true); cartRepository.save(c); });
        ra.addFlashAttribute("successMessage", "Корзина помечена как удалённая");
        return "redirect:/carts";
    }

    @PostMapping("/restore/{id}")
    public String restore(@PathVariable Long id, RedirectAttributes ra) {
        cartRepository.findById(id).ifPresent(c -> { c.setDeleted(false); cartRepository.save(c); });
        ra.addFlashAttribute("successMessage", "Корзина восстановлена");
        return "redirect:/carts/deleted";
    }
}


