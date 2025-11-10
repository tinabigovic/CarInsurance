package com.example.CarInsurance.converter.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Data
@SuperBuilder
@NoArgsConstructor
public class RiskDTO {

    private long id;

    private String description;

    private List<DriverDTO> drivers;
}
