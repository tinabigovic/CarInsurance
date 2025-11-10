package com.example.CarInsurance.converter.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@NoArgsConstructor
public class AccidentHistoryDTO {

    private long id;

//    mapirace se
    private String timeHappened;

    private boolean wasResponsible;

    private String description;

    private DriverDTO driver;
}
