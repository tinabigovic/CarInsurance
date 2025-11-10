package com.example.CarInsurance.model.person;

import com.example.CarInsurance.converter.GenderConverter;
import com.example.CarInsurance.converter.MaritalStatusConverter;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.*;

import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@Getter
@Setter
@ToString
@AllArgsConstructor
//@Entity
@MappedSuperclass
//@Inheritance(strategy = InheritanceType.JOINED)
public class Person {

    public Person() {
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "jmbg")
    private String jmbg;

    @Column(name = "birth")
    private LocalDateTime birth;

    @Column(name = "is_deleted")
    private boolean isDeleted = false;

    @Convert(converter = GenderConverter.class)
    Gender gender;

    @Convert(converter = MaritalStatusConverter.class)
    MaritalStatus maritalStatus;

}
