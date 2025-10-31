package com.example.pw4.repository;

import com.example.pw4.model.CartItem;
import com.example.pw4.model.Cart;
import com.example.pw4.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    
    List<CartItem> findByCart(Cart cart);
    List<CartItem> findByCartAndDeletedFalse(Cart cart);
    
    Optional<CartItem> findByCartAndProduct(Cart cart, Product product);
}
