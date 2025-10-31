package com.example.pw4.controller;

import com.example.pw4.model.CartItem;
import com.example.pw4.repository.CartItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/cart-items")
@PreAuthorize("hasAuthority('ADMIN')")
public class CartItemAdminController {

    @Autowired
    private CartItemRepository cartItemRepository;

    @GetMapping
    public String list(Model model) {
        List<CartItem> items = cartItemRepository.findAll().stream().filter(ci -> ci.getDeleted() == Boolean.FALSE).toList();
        model.addAttribute("items", items);
        return "cart_items/list";
    }

    @GetMapping("/deleted")
    public String deleted(Model model) {
        List<CartItem> items = cartItemRepository.findAll().stream().filter(ci -> ci.getDeleted() == Boolean.TRUE).toList();
        model.addAttribute("items", items);
        return "cart_items/deleted";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        cartItemRepository.findById(id).ifPresent(ci -> { ci.setDeleted(true); cartItemRepository.save(ci); });
        ra.addFlashAttribute("successMessage", "Позиция корзины помечена как удалённая");
        return "redirect:/cart-items";
    }

    @PostMapping("/restore/{id}")
    public String restore(@PathVariable Long id, RedirectAttributes ra) {
        cartItemRepository.findById(id).ifPresent(ci -> { ci.setDeleted(false); cartItemRepository.save(ci); });
        ra.addFlashAttribute("successMessage", "Позиция корзины восстановлена");
        return "redirect:/cart-items/deleted";
    }
}


