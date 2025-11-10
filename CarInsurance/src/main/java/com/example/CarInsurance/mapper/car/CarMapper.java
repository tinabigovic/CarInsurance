package com.example.CarInsurance.mapper.car;

import com.example.CarInsurance.converter.dto.CarDTO;
import com.example.CarInsurance.mapper.BaseMapper;
import com.example.CarInsurance.model.car.Car;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CarMapper implements BaseMapper<Car, CarDTO> {

    @Autowired
    ModelMapper modelMapper;

    @Override
    public Car dtoToEntity(CarDTO carDto) {
        if(carDto == null){
            return null;
        }
        Car car = new Car();
        if((carDto.getId()) !=  0){
            car.setId(carDto.getId());
        }
        car.setYear(carDto.getYear());
        if (carDto.getIsDeleted().equals("true")) {
            car.setDeleted(true);
        } else {
            car.setDeleted(false);
        }
        car.setModel(modelMapper.dtoToEntity(carDto.getModel()));

        return car;
    }

    @Override
    public CarDTO entityToDto(Car car) {
        if (car == null){
            return null;
        }
        CarDTO carDTO = new CarDTO();
        carDTO.setId(car.getId());
        carDTO.setYear(car.getYear());
            if (car.isDeleted() == true) {
                carDTO.setIsDeleted("true");
            } else {
                carDTO.setIsDeleted("false");
            }
        carDTO.setModel(modelMapper.entityToDto(car.getModel()));
        return carDTO;
    }
}
