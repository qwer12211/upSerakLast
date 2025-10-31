package com.example.pw4.controller;

import com.example.pw4.model.OrderItem;
import com.example.pw4.repository.OrderItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/order-items")
@PreAuthorize("hasAuthority('ADMIN')")
public class OrderItemAdminController {

    @Autowired
    private OrderItemRepository orderItemRepository;

    @GetMapping
    public String list(Model model) {
        List<OrderItem> items = orderItemRepository.findAll();
        model.addAttribute("items", items);
        return "order_items/list";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        orderItemRepository.deleteById(id);
        ra.addFlashAttribute("successMessage", "Позиция заказа удалена");
        return "redirect:/order-items";
    }
}


