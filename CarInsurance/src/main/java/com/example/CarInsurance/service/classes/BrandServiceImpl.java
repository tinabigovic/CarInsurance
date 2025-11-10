package com.example.CarInsurance.service.classes;

import com.example.CarInsurance.converter.dto.BrandDTO;
import com.example.CarInsurance.mapper.car.BrandMapper;
import com.example.CarInsurance.model.car.Brand;
import com.example.CarInsurance.repository.BrandRepository;
import com.example.CarInsurance.service.interfaces.BrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BrandServiceImpl implements BrandService {
    @Autowired
    BrandRepository brandRepository;

    @Autowired
    BrandMapper brandMapper;

    @Override
    public List<BrandDTO> allBrand() {
        return brandMapper.entityToDto(brandRepository.findAll());
    }
    @Override
    public List<BrandDTO> allBrandIsNotDeleted() {
        return brandMapper.entityToDto(brandRepository.findByIsDeleted(true));
    }

    @Override
    public void deleteBrand(long id) {
        Brand brand = brandRepository.findById(id).get();
        brand.setDeleted(true);
        brandRepository.save(brand);
    }

    @Override
    public void restoreBrand(long id) {
        Brand brand = brandRepository.findById(id).get();
        brand.setDeleted(false);
        brandRepository.save(brand);
    }

    @Override
    public void saveBrand(BrandDTO brand) {
        brand.setIsDeleted("false");
        Brand newBrand = brandMapper.dtoToEntity(brand);
        brandRepository.save(newBrand);
    }

    @Override
    public void updateBrand(long id, BrandDTO brand) {
        Brand newBrand = brandRepository.findById(id).get();
        Brand brandEntity = brandMapper.dtoToEntity(brand);
        newBrand.setName(brandEntity.getName());
        brandRepository.save(newBrand);
    }

    @Override
    public BrandDTO getBrandById(long id) {
        Brand brand = brandRepository.findById(id).get();
        BrandDTO brandDTO = brandMapper.entityToDto(brand);
        return brandDTO;
    }
}
