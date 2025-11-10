package com.example.CarInsurance.mapper.person;

import com.example.CarInsurance.converter.dto.ZipDTO;
import com.example.CarInsurance.mapper.BaseMapper;
import com.example.CarInsurance.model.person.Zip;
import org.springframework.stereotype.Component;

@Component
public class ZipMapper implements BaseMapper<Zip, ZipDTO> {

    @Override
    public Zip dtoToEntity(ZipDTO zipDTO) {
        if(zipDTO == null) {
            return null;
        }
        Zip zip = new Zip();
        if (zipDTO.getIsDeleted().equals("true")) {
            zip.setDeleted(true);
        } else {
            zip.setDeleted(false);
        }
        zip.setId(zipDTO.getId());
        zip.setZipNumber(zipDTO.getZipNumber());
        return zip;
    }

    @Override
    public ZipDTO entityToDto(Zip zip) {
        if (zip==null){
            return null;
        }
        ZipDTO zipDTO = new ZipDTO();
        if(zip.isDeleted() == true){
            zipDTO.setIsDeleted("true");
        }else{
            zipDTO.setIsDeleted("false");
        }
        zipDTO.setId(zip.getId());
        zipDTO.setZipNumber(zip.getZipNumber());
        return zipDTO;
    }

}
