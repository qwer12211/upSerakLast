package com.example.pw4.controller;

import com.example.pw4.dto.CartItemDto;
import com.example.pw4.dto.OrderDto;
import com.example.pw4.service.CartService;
import com.example.pw4.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/checkout")
public class CheckoutController {

    @Autowired
    private CartService cartService;

    @Autowired
    private OrderService orderService;

    @GetMapping
    public String checkout(Model model, Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }
        
        String username = authentication.getName();
        List<CartItemDto> cartItems = cartService.getCartItems(username);
        
        if (cartItems.isEmpty()) {
            return "redirect:/cart";
        }
        
        model.addAttribute("cartItems", cartItems);
        
        // Подсчет общей суммы
        double totalAmount = cartItems.stream()
                .mapToDouble(item -> item.getQuantity() * item.getProduct().getPrice().doubleValue())
                .sum();
        model.addAttribute("totalAmount", totalAmount);
        
        // Создаем пустой объект заказа для формы
        OrderDto order = new OrderDto();
        model.addAttribute("order", order);
        
        return "checkout";
    }

    @PostMapping("/place-order")
    public String placeOrder(@ModelAttribute OrderDto orderDto,
                            Authentication authentication,
                            RedirectAttributes redirectAttributes) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }
        
        try {
            String username = authentication.getName();
            OrderDto createdOrder = orderService.createOrderFromCart(username, orderDto);
            
            // Очищаем корзину после успешного заказа
            cartService.clearCart(username);
            
            redirectAttributes.addFlashAttribute("successMessage", "Заказ успешно оформлен! Номер заказа: " + createdOrder.getOrderNumber());
            return "redirect:/my-orders";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка при оформлении заказа: " + e.getMessage());
            return "redirect:/checkout";
        }
    }
}
