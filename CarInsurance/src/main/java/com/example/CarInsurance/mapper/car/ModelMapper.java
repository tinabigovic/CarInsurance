package com.example.CarInsurance.mapper.car;

import com.example.CarInsurance.converter.dto.ModelDTO;
import com.example.CarInsurance.mapper.BaseMapper;
import com.example.CarInsurance.model.car.Model;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ModelMapper implements BaseMapper<Model, ModelDTO> {

    @Autowired
    BrandMapper brandMapper;

    private String yearsToString(List<Integer> years) {
        String yearsString="";
        if(years==null){
            System.out.println("lista je prazna");
        }
        if (years != null) {
            for (int year : years) {
                yearsString += year + " ";
            }
        }
        System.out.println(yearsString);
        return yearsString;
    }

    private List<Integer> yearsToList(String years){
        List<Integer> list = new ArrayList<>();
        if(years == null || years.equals(" ")){
            return list;
        }
        String[] split = years.split(" ");
        for(int i = 0; i < split.length; i++){
            list.add(Integer.parseInt(split[i]));
        }
        return list;
    }

    @Override
    public Model dtoToEntity(ModelDTO modelDTO) {
        if(modelDTO == null){
            return null;
        }
        Model model = new Model();
        model.setId(modelDTO.getId());
        model.setName(modelDTO.getName());
        model.setBrand(brandMapper.dtoToEntity(modelDTO.getBrand()));
        model.setYears( yearsToList(modelDTO.getYears()));
        if (modelDTO.getIsDeleted().equals("true")) {
            model.setDeleted(true);
        } else {
            model.setDeleted(false);
        }
        return  model;

    }

    @Override
    public ModelDTO entityToDto(Model model) {
        if(model == null) {
            return null;
        }
        ModelDTO modelDTO = new ModelDTO();
        modelDTO.setId(model.getId());
        modelDTO.setName(model.getName());
        modelDTO.setBrand(brandMapper.entityToDto(model.getBrand()));
        modelDTO.setYears(yearsToString(model.getYears()));
        if (model.isDeleted() == true) {
            modelDTO.setIsDeleted("true");
        } else {
            modelDTO.setIsDeleted("false");
        }
        return modelDTO;
    }
}
