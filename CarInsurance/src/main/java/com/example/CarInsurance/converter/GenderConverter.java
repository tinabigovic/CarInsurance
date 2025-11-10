package com.example.CarInsurance.converter;

import com.example.CarInsurance.model.person.Gender;

import javax.persistence.AttributeConverter;
import javax.persistence.Converter;

@Converter
public class GenderConverter implements AttributeConverter<Gender, Integer> {
    @Override
    public Integer convertToDatabaseColumn(Gender attribute) {
        if (attribute == null)
            return null;

        switch (attribute) {
            case FEMALE:
                return 1;

            case MALE:
                return 2;

            case OTHER:
                return 3;

            default:
                throw new IllegalArgumentException(attribute + " not supported.");
        }
    }

    @Override
    public Gender convertToEntityAttribute(Integer dbData) {
        if (dbData == null)
            return null;

        switch (dbData) {
            case 1:
                return Gender.FEMALE;

            case 2:
                return Gender.MALE;

            case 3:
                return Gender.OTHER;

            default:
                throw new IllegalArgumentException(dbData + " not supported.");
        }
    }
}
