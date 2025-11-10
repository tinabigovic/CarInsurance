package com.example.CarInsurance.converter.dto;
import lombok.*;
import lombok.experimental.SuperBuilder;

import javax.persistence.Entity;

@Data
@SuperBuilder
@NoArgsConstructor
public class SubscriberRoleDTO {

    private Long id;

    private String name;

}
