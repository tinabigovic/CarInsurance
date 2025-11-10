package com.example.CarInsurance.converter;

import com.example.CarInsurance.model.person.MaritalStatus;

import javax.persistence.AttributeConverter;
import javax.persistence.Converter;

@Converter
public class MaritalStatusConverter implements AttributeConverter<MaritalStatus, Integer> {
    @Override
    public Integer convertToDatabaseColumn(MaritalStatus attribute) {
        if (attribute == null)
            return null;

        switch (attribute) {
            case SINGLE:
                return 1;

            case MARRIED:
                return 2;

            case DIVORCED:
                return 3;

            case WIDOWED:
                return 4;

            case OTHER:
                return 5;

            default:
                throw new IllegalArgumentException(attribute + " not supported.");
        }
    }

    @Override
    public MaritalStatus convertToEntityAttribute(Integer dbData) {
        if (dbData == null)
            return null;

        switch (dbData) {
            case 1:
                return MaritalStatus.SINGLE;

            case 2:
                return MaritalStatus.MARRIED;

            case 3:
                return MaritalStatus.DIVORCED;

            case 4:
                return MaritalStatus.WIDOWED;

            case 5:
                return MaritalStatus.OTHER;

            default:
                throw new IllegalArgumentException(dbData + " not supported.");
        }
    }
}
