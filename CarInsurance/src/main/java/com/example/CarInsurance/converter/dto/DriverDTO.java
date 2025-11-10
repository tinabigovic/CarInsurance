package com.example.CarInsurance.converter.dto;

import com.example.CarInsurance.model.person.Gender;
import com.example.CarInsurance.model.person.MaritalStatus;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@NoArgsConstructor
public class DriverDTO {

    private long id;

    private String firstName;

    private String lastName;

    private String jmbg;

    private String birth;

    private Gender gender;

    private MaritalStatus maritalStatus;

    private String licenceNum;

    private String licenceObtained;

    private int yearsInsured;

   // private List<ProposalDTO> proposals;

  //  private List<RiskDTO> risks;

   // private List<AccidentHistoryDTO> accidentHistories;

    private ContactDTO contact;

    private AddressDTO address;
}
