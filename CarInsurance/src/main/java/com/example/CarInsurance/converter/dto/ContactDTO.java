package com.example.CarInsurance.converter.dto;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@NoArgsConstructor
public class ContactDTO {

    private Long id;

    private String homePhone;

    private String mobilePhone;

    private String email;

}
