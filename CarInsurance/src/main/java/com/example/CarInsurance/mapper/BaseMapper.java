package com.example.CarInsurance.mapper;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public interface BaseMapper<E, D> {

    public E dtoToEntity(D dto);

    public D entityToDto(E entity);

    default List<D> entityToDto(List<E> entities){
        List<D> dtoList = new ArrayList<>();
        for (E entity: entities){
            dtoList.add(entityToDto(entity));
        }
        return dtoList;
    }

    default  List<E> dtoToEntity(List<D> dtos) {
        List<E> entityList = new ArrayList<>();
        if(dtos == null){
            return entityList;
        }
        for (D dto: dtos){
            entityList.add(dtoToEntity(dto));
        }
        return entityList;
    }
}
