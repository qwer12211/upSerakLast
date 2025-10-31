package com.example.pw4.service;

import com.example.pw4.dto.CartItemDto;
import java.util.List;

public interface CartService {
    List<CartItemDto> getCartItems(String username);
    void addToCart(String username, Long productId, Integer quantity);
    void updateCartItem(String username, Long cartItemId, Integer quantity);
    void removeFromCart(String username, Long cartItemId);
    void clearCart(String username);
}
