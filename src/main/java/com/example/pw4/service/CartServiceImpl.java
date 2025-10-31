package com.example.pw4.service;

import com.example.pw4.dto.CartItemDto;
import com.example.pw4.dto.ProductDto;
import com.example.pw4.model.Cart;
import com.example.pw4.model.CartItem;
import com.example.pw4.model.Product;
import com.example.pw4.model.User;
import com.example.pw4.repository.CartRepository;
import com.example.pw4.repository.CartItemRepository;
import com.example.pw4.repository.UserRepository;
import com.example.pw4.repository.ProductRepository;
import com.example.pw4.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CartServiceImpl implements CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    @Override
    @Transactional(readOnly = true)
    public List<CartItemDto> getCartItems(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Пользователь не найден: " + username));
        
        Cart cart = cartRepository.findByUser(user)
                .orElse(null);
        
        if (cart == null) {
            return List.of();
        }
        
        return cartItemRepository.findByCartAndDeletedFalse(cart).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public void addToCart(String username, Long productId, Integer quantity) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Пользователь не найден: " + username));
        
        Product product = productRepository.findByIdAndDeletedFalse(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Товар не найден с id: " + productId));
        
        Cart cart = cartRepository.findByUser(user)
                .orElseGet(() -> {
                    Cart newCart = new Cart(user);
                    return cartRepository.save(newCart);
                });
        
        // Проверяем, есть ли уже такой товар в корзине
        CartItem existingItem = cartItemRepository.findByCartAndProduct(cart, product)
                .orElse(null);
        
        if (existingItem != null) {
            existingItem.setQuantity(existingItem.getQuantity() + quantity);
            cartItemRepository.save(existingItem);
        } else {
            CartItem cartItem = new CartItem(quantity, cart, product);
            cartItemRepository.save(cartItem);
        }
    }

    @Override
    public void updateCartItem(String username, Long cartItemId, Integer quantity) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Пользователь не найден: " + username));
        
        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new ResourceNotFoundException("Элемент корзины не найден с id: " + cartItemId));
        
        // Проверяем, что элемент корзины принадлежит пользователю
        if (!cartItem.getCart().getUser().getUsername().equals(username)) {
            throw new ResourceNotFoundException("Элемент корзины не принадлежит пользователю");
        }
        
        if (quantity <= 0) {
            cartItem.setDeleted(true);
        } else {
            cartItem.setQuantity(quantity);
        }
        
        cartItemRepository.save(cartItem);
    }

    @Override
    public void removeFromCart(String username, Long cartItemId) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Пользователь не найден: " + username));
        
        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new ResourceNotFoundException("Элемент корзины не найден с id: " + cartItemId));
        
        // Проверяем, что элемент корзины принадлежит пользователю
        if (!cartItem.getCart().getUser().getUsername().equals(username)) {
            throw new ResourceNotFoundException("Элемент корзины не принадлежит пользователю");
        }
        
        cartItem.setDeleted(true);
        cartItemRepository.save(cartItem);
    }

    @Override
    public void clearCart(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Пользователь не найден: " + username));
        
        Cart cart = cartRepository.findByUser(user)
                .orElse(null);
        
        if (cart != null) {
            List<CartItem> cartItems = cartItemRepository.findByCartAndDeletedFalse(cart);
            cartItems.forEach(item -> item.setDeleted(true));
            cartItemRepository.saveAll(cartItems);
        }
    }

    private CartItemDto convertToDto(CartItem cartItem) {
        ProductDto productDto = new ProductDto();
        productDto.setId(cartItem.getProduct().getId());
        productDto.setProductName(cartItem.getProduct().getProductName());
        productDto.setPrice(cartItem.getProduct().getPrice());
        productDto.setProductImageURL(cartItem.getProduct().getProductImageURL());
        
        return new CartItemDto(cartItem.getId(), cartItem.getQuantity(), productDto);
    }
}
