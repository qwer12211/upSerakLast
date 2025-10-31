package com.example.pw4.repository;

import com.example.pw4.model.Brand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BrandRepository extends JpaRepository<Brand, Long> {
    
    List<Brand> findByDeletedFalse();
    
    Optional<Brand> findByIdAndDeletedFalse(Long id);
    
    @Query("SELECT b FROM Brand b WHERE b.deleted = false AND b.brandName LIKE %:name%")
    List<Brand> findByNameContainingIgnoreCase(@Param("name") String name);
    
    boolean existsByBrandNameAndDeletedFalse(String brandName);
}
