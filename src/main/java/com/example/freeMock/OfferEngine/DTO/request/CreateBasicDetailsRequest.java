package com.example.freeMock.OfferEngine.DTO.request;

import com.example.freeMock.OfferEngine.Enums.OfferSection;
import com.example.freeMock.OfferEngine.Enums.OfferType;
import com.example.freeMock.OfferEngine.validator.ValidateOfferSection;
import com.fasterxml.jackson.databind.JsonNode;
import lombok.Data;


@Data
@ValidateOfferSection(OfferSection.BASIC_DETAILS)
//todo: annotation should
public class CreateBasicDetailsRequest implements OfferRequest {
    private String entityCode;
    private OfferType offerType;
    // todo: no need for offer section  enum
    private OfferSection section;
    private JsonNode sectionData;
}
