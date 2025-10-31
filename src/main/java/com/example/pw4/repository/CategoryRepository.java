package com.example.pw4.repository;

import com.example.pw4.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    
    List<Category> findByDeletedFalse();
    
    Optional<Category> findByIdAndDeletedFalse(Long id);
    
    @Query("SELECT c FROM Category c WHERE c.deleted = false AND c.categoryName LIKE %:name%")
    List<Category> findByNameContainingIgnoreCase(@Param("name") String name);
    
    boolean existsByCategoryNameAndDeletedFalse(String categoryName);
}
