package com.example.CarInsurance.converter;


import com.example.CarInsurance.model.proposal.ProposalStatus;

import javax.persistence.AttributeConverter;
import javax.persistence.Converter;

@Converter
public class ProposalStatusConverter implements AttributeConverter<ProposalStatus,Integer> {
    @Override
    public Integer convertToDatabaseColumn(ProposalStatus attribute) {
        if (attribute == null)
            return null;

        switch (attribute) {
            case INITIALIZED:
                return 1;

            case SUBSCRIBER_ADDED:
                return 2;

            case CAR_ADDED:
                return 3;

            case DRIVERS_ADDED:
                return 4;

            case INSURANCE_PLAN_ADDED:
                return 5;

            case PAID:
                return 6;

            case CONFIRMED:
                return 7;

            default:
                throw new IllegalArgumentException(attribute + " not supported.");
        }
    }

    @Override
    public ProposalStatus convertToEntityAttribute(Integer dbData) {
        if (dbData == null)
            return null;

        switch (dbData) {
            case 1:
                return ProposalStatus.INITIALIZED;

            case 2:
                return ProposalStatus.SUBSCRIBER_ADDED;

            case 3:
                return ProposalStatus.CAR_ADDED;

            case 4:
                return ProposalStatus.DRIVERS_ADDED;

            case 5:
                return ProposalStatus.INSURANCE_PLAN_ADDED;

            case 6:
                return ProposalStatus.PAID;

            case 7:
                return ProposalStatus.CONFIRMED;

            default:
                throw new IllegalArgumentException(dbData + " not supported.");
        }
    }
}
