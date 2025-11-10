package com.example.CarInsurance.converter.dto;

import com.example.CarInsurance.model.person.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@NoArgsConstructor
public class SubscriberDTO {

    private long id;

    private String firstName;

    private String lastName;

    private String jmbg;

    private String birth;

    private Gender gender;

    private MaritalStatus maritalStatus;

    private SubscriberRoleDTO subscriberRole;

//    private List <ProposalDTO> proposals;

    private ContactDTO contact;

    private AddressDTO address;

}
