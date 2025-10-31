package com.example.pw4.repository;

import com.example.pw4.model.Cart;
import com.example.pw4.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
    
    Optional<Cart> findByUserAndDeletedFalse(User user);
    Optional<Cart> findByUser(User user);
}
