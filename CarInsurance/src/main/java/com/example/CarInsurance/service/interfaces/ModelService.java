package com.example.CarInsurance.service.interfaces;

import com.example.CarInsurance.converter.dto.CarDTO;
import com.example.CarInsurance.converter.dto.ModelDTO;


import java.util.List;

public interface ModelService {

    public List<ModelDTO> allModel();

    public List<ModelDTO> allModelIsNotDeleted();

    public void deleteModel(long id);

    public void restoreModel(long id);

    public void saveModel(ModelDTO model);

    public ModelDTO getModelById(long id);

    public void updateModel(long id, ModelDTO model);

    public ModelDTO setBrand(long idBrand, ModelDTO model);
    public List<ModelDTO> getModelByBrand (long idBrand);

    public List<CarDTO> getCars(long idModel);
}
