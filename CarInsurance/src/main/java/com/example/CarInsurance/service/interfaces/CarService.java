package com.example.CarInsurance.service.interfaces;

import com.example.CarInsurance.converter.dto.CarDTO;

import java.util.List;

public interface CarService {
    public void addCar (CarDTO carDTO);
    public List<CarDTO> allCars();
    public List<CarDTO> allCarsIsNotDeleted();
    public void deleteCar(long id);
    public void restoreCar(long id);
    public void saveCar (CarDTO car);
    public CarDTO getCardById(long id);
    public CarDTO updateCar(long id, CarDTO car);
}
