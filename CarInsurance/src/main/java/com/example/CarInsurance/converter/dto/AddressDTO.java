package com.example.CarInsurance.converter.dto;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@NoArgsConstructor
public class AddressDTO {

    private Long id;

    private String street;

    private String streetNumber;

    private ZipDTO zip;

    private CityDTO city;

    private String isDeleted;

}
