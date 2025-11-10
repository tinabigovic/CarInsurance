package com.example.CarInsurance.service.classes;

import com.example.CarInsurance.converter.dto.BrandDTO;
import com.example.CarInsurance.converter.dto.CarDTO;
import com.example.CarInsurance.converter.dto.ModelDTO;
import com.example.CarInsurance.mapper.car.BrandMapper;
import com.example.CarInsurance.mapper.car.CarMapper;
import com.example.CarInsurance.mapper.car.ModelMapper;
import com.example.CarInsurance.model.car.Brand;
import com.example.CarInsurance.model.car.Car;
import com.example.CarInsurance.model.car.Model;
import com.example.CarInsurance.repository.BrandRepository;
import com.example.CarInsurance.repository.ModelRepository;
import com.example.CarInsurance.service.interfaces.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ModelServiceImpl implements ModelService {

    @Autowired
    ModelRepository modelRepository;

    @Autowired
    BrandRepository brandRepository;

    @Autowired
    ModelMapper modelMapper;

    @Autowired
    BrandMapper brandMapper;

    @Autowired
    CarMapper carMapper;

    @Override
    public List<ModelDTO> allModel() {
        return modelMapper.entityToDto(modelRepository.findAll());
    }

    @Override
    public List<ModelDTO> allModelIsNotDeleted() {
        return modelMapper.entityToDto(modelRepository.findByIsDeleted(true));
    }

    @Override
    public void deleteModel(long id) {
        Model model = modelRepository.findById(id).get();
        model.setDeleted(true);
        modelRepository.save(model);
    }

    @Override
    public void restoreModel(long id) {
        Model model = modelRepository.findById(id).get();
        model.setDeleted(false);
        modelRepository.save(model);
    }

    @Override
    public void saveModel(ModelDTO model) {
        model.setIsDeleted("false");
        Model newModel =modelMapper.dtoToEntity(model);
        modelRepository.save(newModel);
    }

    @Override
    public ModelDTO getModelById(long id) {
        Model model = modelRepository.findById(id).get();
        ModelDTO modelDTO = modelMapper.entityToDto(model);
        return modelDTO;
    }

    @Override
    public void updateModel(long id, ModelDTO model) {
        Model newModel = modelRepository.findById(id).get();
        Model modelEntity = modelMapper.dtoToEntity(model);
        newModel.setName(modelEntity.getName());
        newModel.setBrand(modelEntity.getBrand());
        newModel.setYears(modelEntity.getYears());
        modelRepository.save(newModel);
    }

    @Override
    public ModelDTO setBrand(long idBrand, ModelDTO model) {
        Brand brand = brandRepository.findById(idBrand).get();
        BrandDTO brandDTO = brandMapper.entityToDto(brand);
        model.setBrand(brandDTO);
        return model;
    }

    @Override
    public List<ModelDTO> getModelByBrand(long idBrand) {
        Brand brand = brandRepository.findById(idBrand).get();
        List<Model> models = brand.getModels();
        List<ModelDTO> modelsDTO = modelMapper.entityToDto(models);
        return modelsDTO;
    }

    @Override
    public List<CarDTO> getCars(long idModel) {
        Model model = modelRepository.findById(idModel).get();
        List<Car> cars = model.getCars();
        return  carMapper.entityToDto(cars);
    }
}
