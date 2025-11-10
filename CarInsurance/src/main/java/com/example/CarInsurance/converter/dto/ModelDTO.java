package com.example.CarInsurance.converter.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@NoArgsConstructor
public class ModelDTO {

    private long id;

    private String name;

    private BrandDTO brand;

    private String years;

    private String isDeleted;



}
