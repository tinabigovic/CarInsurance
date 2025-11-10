package com.example.CarInsurance.mapper.car;

import com.example.CarInsurance.converter.dto.BrandDTO;
import com.example.CarInsurance.mapper.BaseMapper;
import com.example.CarInsurance.model.car.Brand;
import org.springframework.stereotype.Component;

@Component
public class BrandMapper implements BaseMapper<Brand, BrandDTO> {

    @Override
    public Brand dtoToEntity(BrandDTO brandDto) {
        if(brandDto == null){
            return null;
        }
        Brand brand = new Brand();
        brand.setId(brandDto.getId());
        brand.setName(brandDto.getName());
        if (brandDto.getIsDeleted().equals("true")) {
            brand.setDeleted(true);
        } else {
            brand.setDeleted(false);
        }
        return  brand;
    }

    @Override
    public BrandDTO entityToDto(Brand brand) {
        if(brand == null) {
            return null;
        }
        BrandDTO brandDTO = new BrandDTO();
        brandDTO.setId(brand.getId());
        brandDTO.setName(brand.getName());
        if (brand.isDeleted() == true) {
            brandDTO.setIsDeleted("true");
        } else {
            brandDTO.setIsDeleted("false");
        }
        return brandDTO;
    }
}
