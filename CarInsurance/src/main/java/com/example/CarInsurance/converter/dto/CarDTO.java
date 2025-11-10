package com.example.CarInsurance.converter.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@NoArgsConstructor
public class CarDTO {

    private long id;

    private int year;

    private ModelDTO model;

    private String isDeleted;



}
