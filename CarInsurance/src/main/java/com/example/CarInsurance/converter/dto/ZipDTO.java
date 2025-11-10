package com.example.CarInsurance.converter.dto;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@NoArgsConstructor
public class ZipDTO {

    private Long id;

    private int zipNumber;

    private String isDeleted;

}
