package com.example.pw4.service;

import com.example.pw4.dto.ProductDto;
import com.example.pw4.model.Product;
import com.example.pw4.model.Category;
import com.example.pw4.model.Brand;
import com.example.pw4.repository.ProductRepository;
import com.example.pw4.repository.CategoryRepository;
import com.example.pw4.repository.BrandRepository;
import com.example.pw4.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private BrandRepository brandRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ProductDto> getAllProducts() {
        return productRepository.findByDeletedFalse().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public ProductDto getProductById(Long id) {
        Product product = productRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Товар не найден с id: " + id));
        return convertToDto(product);
    }

    @Override
    public ProductDto createProduct(ProductDto productDto) {
        Product product = convertToEntity(productDto);
        product = productRepository.save(product);
        return convertToDto(product);
    }

    @Override
    public ProductDto updateProduct(Long id, ProductDto productDto) {
        Product existingProduct = productRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Товар не найден с id: " + id));
        
        existingProduct.setProductName(productDto.getProductName());
        existingProduct.setProductDescription(productDto.getProductDescription());
        existingProduct.setPrice(productDto.getPrice());
        existingProduct.setStockQuantity(productDto.getStockQuantity());
        existingProduct.setProductImageURL(productDto.getProductImageURL());
        existingProduct.setModel(productDto.getModel());
        existingProduct.setIsActive(productDto.getIsActive());
        
        // Обновляем категорию и бренд
        if (productDto.getCategoryId() != null) {
            Category category = categoryRepository.findByIdAndDeletedFalse(productDto.getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Категория не найдена с id: " + productDto.getCategoryId()));
            existingProduct.setCategory(category);
        }
        
        if (productDto.getBrandId() != null) {
            Brand brand = brandRepository.findByIdAndDeletedFalse(productDto.getBrandId())
                    .orElseThrow(() -> new ResourceNotFoundException("Бренд не найден с id: " + productDto.getBrandId()));
            existingProduct.setBrand(brand);
        }
        
        Product updatedProduct = productRepository.save(existingProduct);
        return convertToDto(updatedProduct);
    }

    @Override
    public void deleteProduct(Long id) {
        Product product = productRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Товар не найден с id: " + id));
        product.setDeleted(true);
        productRepository.save(product);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductDto> getDeletedProducts() {
        return productRepository.findAll().stream()
                .filter(product -> product.getDeleted())
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public void restoreProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Товар не найден с id: " + id));
        product.setDeleted(false);
        productRepository.save(product);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductDto> getFeaturedProducts() {
        return productRepository.findInStock().stream()
                .limit(8) // Показываем только 8 товаров на главной странице
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductDto> getProductsByCategory(Long categoryId) {
        Category category = categoryRepository.findByIdAndDeletedFalse(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Категория не найдена с id: " + categoryId));
        return productRepository.findByCategoryAndDeletedFalse(category).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductDto> getProductsByBrand(Long brandId) {
        Brand brand = brandRepository.findByIdAndDeletedFalse(brandId)
                .orElseThrow(() -> new ResourceNotFoundException("Бренд не найден с id: " + brandId));
        return productRepository.findByBrandAndDeletedFalse(brand).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductDto> searchProducts(String query) {
        return productRepository.findByNameContainingIgnoreCase(query).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductDto> getActiveProducts() {
        return productRepository.findByIsActiveTrueAndDeletedFalse().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    private ProductDto convertToDto(Product product) {
        ProductDto dto = new ProductDto();
        dto.setId(product.getId());
        dto.setProductName(product.getProductName());
        dto.setProductDescription(product.getProductDescription());
        dto.setPrice(product.getPrice());
        dto.setStockQuantity(product.getStockQuantity());
        dto.setProductImageURL(product.getProductImageURL());
        dto.setModel(product.getModel());
        dto.setIsActive(product.getIsActive());
        
        if (product.getCategory() != null) {
            dto.setCategoryId(product.getCategory().getId());
            dto.setCategoryName(product.getCategory().getCategoryName());
        }
        
        if (product.getBrand() != null) {
            dto.setBrandId(product.getBrand().getId());
            dto.setBrandName(product.getBrand().getBrandName());
        }
        
        return dto;
    }

    private Product convertToEntity(ProductDto productDto) {
        Product product = new Product();
        product.setProductName(productDto.getProductName());
        product.setProductDescription(productDto.getProductDescription());
        product.setPrice(productDto.getPrice());
        product.setStockQuantity(productDto.getStockQuantity());
        product.setProductImageURL(productDto.getProductImageURL());
        product.setModel(productDto.getModel());
        product.setIsActive(productDto.getIsActive());
        
        if (productDto.getCategoryId() != null) {
            Category category = categoryRepository.findByIdAndDeletedFalse(productDto.getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Категория не найдена с id: " + productDto.getCategoryId()));
            product.setCategory(category);
        }
        
        if (productDto.getBrandId() != null) {
            Brand brand = brandRepository.findByIdAndDeletedFalse(productDto.getBrandId())
                    .orElseThrow(() -> new ResourceNotFoundException("Бренд не найден с id: " + productDto.getBrandId()));
            product.setBrand(brand);
        }
        
        return product;
    }
}
