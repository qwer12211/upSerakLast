package com.example.pw4.service;

import com.example.pw4.dto.BrandDto;
import com.example.pw4.model.Brand;
import com.example.pw4.repository.BrandRepository;
import com.example.pw4.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class BrandServiceImpl implements BrandService {

    @Autowired
    private BrandRepository brandRepository;

    @Override
    @Transactional(readOnly = true)
    public List<BrandDto> getAllBrands() {
        return brandRepository.findByDeletedFalse().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public BrandDto getBrandById(Long id) {
        Brand brand = brandRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Бренд не найден с id: " + id));
        return convertToDto(brand);
    }

    @Override
    public BrandDto createBrand(BrandDto brandDto) {
        Brand brand = convertToEntity(brandDto);
        brand = brandRepository.save(brand);
        return convertToDto(brand);
    }

    @Override
    public BrandDto updateBrand(Long id, BrandDto brandDto) {
        Brand existingBrand = brandRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Бренд не найден с id: " + id));
        
        existingBrand.setBrandName(brandDto.getBrandName());
        existingBrand.setBrandDescription(brandDto.getBrandDescription());
        existingBrand.setCountry(brandDto.getCountry());
        
        Brand updatedBrand = brandRepository.save(existingBrand);
        return convertToDto(updatedBrand);
    }

    @Override
    public void deleteBrand(Long id) {
        Brand brand = brandRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Бренд не найден с id: " + id));
        brand.setDeleted(true);
        brandRepository.save(brand);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BrandDto> getDeletedBrands() {
        return brandRepository.findAll().stream()
                .filter(brand -> brand.getDeleted())
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public void restoreBrand(Long id) {
        Brand brand = brandRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Бренд не найден с id: " + id));
        brand.setDeleted(false);
        brandRepository.save(brand);
    }

    private BrandDto convertToDto(Brand brand) {
        return new BrandDto(
                brand.getId(),
                brand.getBrandName(),
                brand.getBrandDescription(),
                brand.getCountry(),
                brand.getCreatedAt()
        );
    }

    private Brand convertToEntity(BrandDto brandDto) {
        Brand brand = new Brand();
        brand.setBrandName(brandDto.getBrandName());
        brand.setBrandDescription(brandDto.getBrandDescription());
        brand.setCountry(brandDto.getCountry());
        if (brandDto.getCreatedAt() != null) {
            brand.setCreatedAt(brandDto.getCreatedAt());
        }
        return brand;
    }
}
