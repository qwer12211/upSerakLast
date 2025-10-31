package com.example.pw4.repository;

import com.example.pw4.model.Product;
import com.example.pw4.model.Category;
import com.example.pw4.model.Brand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    List<Product> findByDeletedFalse();
    
    Optional<Product> findByIdAndDeletedFalse(Long id);
    
    List<Product> findByCategoryAndDeletedFalse(Category category);
    
    List<Product> findByBrandAndDeletedFalse(Brand brand);
    
    List<Product> findByIsActiveTrueAndDeletedFalse();
    
    @Query("SELECT p FROM Product p WHERE p.deleted = false AND p.isActive = true AND p.productName LIKE %:name%")
    List<Product> findByNameContainingIgnoreCase(@Param("name") String name);
    
    @Query("SELECT p FROM Product p WHERE p.deleted = false AND p.isActive = true AND p.price BETWEEN :minPrice AND :maxPrice")
    List<Product> findByPriceBetween(@Param("minPrice") BigDecimal minPrice, @Param("maxPrice") BigDecimal maxPrice);
    
    @Query("SELECT p FROM Product p WHERE p.deleted = false AND p.isActive = true AND p.stockQuantity > 0")
    List<Product> findInStock();
    
    @Query("SELECT p FROM Product p WHERE p.deleted = false AND p.isActive = true AND p.stockQuantity = 0")
    List<Product> findOutOfStock();
}
