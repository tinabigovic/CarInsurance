package com.example.CarInsurance.service.classes;

import com.example.CarInsurance.converter.dto.CarDTO;
import com.example.CarInsurance.mapper.car.CarMapper;
import com.example.CarInsurance.model.car.Car;
import com.example.CarInsurance.repository.CarRepository;
import com.example.CarInsurance.service.interfaces.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarServiceImpl implements CarService {

    @Autowired
    CarRepository carRepository;

    @Autowired
    CarMapper carMapper;
    @Override
    public void addCar(CarDTO carDTO) {
        carRepository.save(carMapper.dtoToEntity(carDTO));
    }

    @Override
    public List<CarDTO> allCars() {
        return  carMapper.entityToDto(carRepository.findAll());
    }

    @Override
    public List<CarDTO> allCarsIsNotDeleted() {

        return  carMapper.entityToDto(carRepository.findByIsDeleted(false));
    }

    @Override
    public void deleteCar(long id) {
//        Optional<Car> c = cr.findById(id).orElseThrow(() -> new RuntimeException("Taj auto sa tim id ne postoji"));
        Car carDelete = carRepository.findById(id).get();
        carDelete.setDeleted(true);;
        carRepository.save(carDelete);
    }

    @Override
    public void restoreCar(long id) {
        Car car = carRepository.findById(id).get();
        car.setDeleted(false);
        carRepository.save(car);
    }

    @Override
    public void saveCar(CarDTO car) {
        car.setIsDeleted("false");
        Car newCar = carMapper.dtoToEntity(car);
        carRepository.save(newCar);
    }

    @Override
    public CarDTO getCardById(long id) {
        Car brand = carRepository.findById(id).get();
        CarDTO carDTO = carMapper.entityToDto(brand);
        return carDTO;
    }

    @Override
    public CarDTO updateCar(long id, CarDTO car) {
        Car newCar = carRepository.findById(id).get();
        Car carEntity = carMapper.dtoToEntity(car);
        newCar.setYear(carEntity.getYear());
        newCar.setModel(carEntity.getModel());
        newCar.getModel().setBrand(carEntity.getModel().getBrand());
        carRepository.save(newCar);
        CarDTO newCarDTO = carMapper.entityToDto(newCar);
        return  newCarDTO;
    }

}
