package com.example.pw4.repository;

import com.example.pw4.model.Order;
import com.example.pw4.model.User;
import com.example.pw4.model.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    
    List<Order> findByDeletedFalse();
    
    Optional<Order> findByIdAndDeletedFalse(Long id);
    
    List<Order> findByUserAndDeletedFalse(User user);
    
    List<Order> findByOrderStatusAndDeletedFalse(OrderStatus orderStatus);
    
    @Query("SELECT o FROM Order o WHERE o.deleted = false AND o.orderNumber = :orderNumber")
    Optional<Order> findByOrderNumber(@Param("orderNumber") String orderNumber);
    
    @Query("SELECT o FROM Order o WHERE o.deleted = false AND o.createdAt BETWEEN :startDate AND :endDate")
    List<Order> findByCreatedAtBetween(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT o FROM Order o WHERE o.deleted = false AND o.user = :user ORDER BY o.createdAt DESC")
    List<Order> findByUserOrderByCreatedAtDesc(@Param("user") User user);
}
