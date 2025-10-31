package com.example.pw4.service;

import com.example.pw4.dto.ProductDto;
import java.util.List;

public interface ProductService {
    List<ProductDto> getAllProducts();
    ProductDto getProductById(Long id);
    ProductDto createProduct(ProductDto productDto);
    ProductDto updateProduct(Long id, ProductDto productDto);
    void deleteProduct(Long id);
    List<ProductDto> getDeletedProducts();
    void restoreProduct(Long id);
    List<ProductDto> getFeaturedProducts();
    List<ProductDto> getProductsByCategory(Long categoryId);
    List<ProductDto> getProductsByBrand(Long brandId);
    List<ProductDto> searchProducts(String query);
    List<ProductDto> getActiveProducts();
}
