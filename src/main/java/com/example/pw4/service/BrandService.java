package com.example.pw4.service;

import com.example.pw4.dto.BrandDto;
import java.util.List;

public interface BrandService {
    List<BrandDto> getAllBrands();
    BrandDto getBrandById(Long id);
    BrandDto createBrand(BrandDto brandDto);
    BrandDto updateBrand(Long id, BrandDto brandDto);
    void deleteBrand(Long id);
    List<BrandDto> getDeletedBrands();
    void restoreBrand(Long id);
}
