package com.example.CarInsurance.converter.dto;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@NoArgsConstructor
public class CountryDTO {

    private Long id;

    private String name;

    private String isDeleted;

}
