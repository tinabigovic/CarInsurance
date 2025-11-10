package com.example.CarInsurance.service.interfaces;

import com.example.CarInsurance.converter.dto.BrandDTO;

import java.util.List;

public interface BrandService {

    public List<BrandDTO> allBrand();

    public List<BrandDTO> allBrandIsNotDeleted();

    public void deleteBrand(long id);

    public void restoreBrand(long id);

    public void saveBrand(BrandDTO brand);

    public void updateBrand(long id, BrandDTO brand);

    public BrandDTO getBrandById(long id);

    
}
