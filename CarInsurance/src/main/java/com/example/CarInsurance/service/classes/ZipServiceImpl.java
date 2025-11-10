package com.example.CarInsurance.service.classes;

import com.example.CarInsurance.converter.dto.ZipDTO;
import com.example.CarInsurance.mapper.person.ZipMapper;
import com.example.CarInsurance.model.person.Zip;
import com.example.CarInsurance.repository.ZipRepository;
import com.example.CarInsurance.service.interfaces.ZipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ZipServiceImpl implements ZipService {

    @Autowired
    ZipRepository zipRepository;

    @Autowired
    ZipMapper zipMapper;
    @Override
    public ZipDTO getZipById(long id) {
        Zip zip = zipRepository.findById(id).get();
        ZipDTO zipDTO = zipMapper.entityToDto(zip);
        return zipDTO;
    }
}
