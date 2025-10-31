package com.example.pw4.controller;

import com.example.pw4.dto.OrderDto;
import com.example.pw4.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/my-orders")
public class MyOrdersController {

    @Autowired
    private OrderService orderService;

    @GetMapping
    public String myOrders(Model model, Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }
        
        String username = authentication.getName();
        List<OrderDto> orders = orderService.getOrdersByUsername(username);
        model.addAttribute("orders", orders);
        
        return "my-orders";
    }

    @GetMapping("/{id}")
    public String viewOrder(@PathVariable Long id, 
                           Model model, 
                           Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }
        
        String username = authentication.getName();
        OrderDto order = orderService.getOrderById(id);
        
        // Проверяем, что заказ принадлежит текущему пользователю
        if (order == null || !order.getUser().getUsername().equals(username)) {
            return "redirect:/my-orders";
        }
        
        model.addAttribute("order", order);
        return "order-details";
    }
}
