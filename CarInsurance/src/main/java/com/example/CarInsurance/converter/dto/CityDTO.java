package com.example.CarInsurance.converter.dto;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@NoArgsConstructor
public class CityDTO {

    private Long id;

    private String name;

    private CountryDTO country;

    private String isDeleted;
}
