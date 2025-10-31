package com.example.pw4.controller;

import com.example.pw4.dto.OrderDto;
import com.example.pw4.model.OrderStatus;
import com.example.pw4.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping
    public String listOrders(Model model) {
        List<OrderDto> orders = orderService.getAllOrders();
        model.addAttribute("orders", orders);
        return "orders/list";
    }

    @GetMapping("/{id}")
    public String viewOrder(@PathVariable Long id, Model model) {
        OrderDto order = orderService.getOrderById(id);
        model.addAttribute("order", order);
        return "orders/view";
    }

    @PostMapping("/update-status/{id}")
    public String updateOrderStatus(@PathVariable Long id, 
                                  @RequestParam OrderStatus orderStatus, 
                                  RedirectAttributes redirectAttributes) {
        try {
            orderService.updateOrderStatus(id, orderStatus);
            redirectAttributes.addFlashAttribute("successMessage", "Статус заказа успешно обновлен");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при обновлении статуса заказа: " + e.getMessage());
        }
        return "redirect:/orders/" + id;
    }

    @PostMapping("/delete/{id}")
    public String deleteOrder(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            orderService.deleteOrder(id);
            redirectAttributes.addFlashAttribute("successMessage", "Заказ успешно удален");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при удалении заказа: " + e.getMessage());
        }
        return "redirect:/orders";
    }

    @GetMapping("/deleted")
    public String listDeletedOrders(Model model) {
        List<OrderDto> orders = orderService.getDeletedOrders();
        model.addAttribute("orders", orders);
        return "orders/deleted";
    }

    @PostMapping("/restore/{id}")
    public String restoreOrder(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            orderService.restoreOrder(id);
            redirectAttributes.addFlashAttribute("successMessage", "Заказ успешно восстановлен");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при восстановлении заказа: " + e.getMessage());
        }
        return "redirect:/orders/deleted";
    }
}
