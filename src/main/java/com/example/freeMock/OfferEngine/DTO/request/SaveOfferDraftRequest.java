package com.example.freeMock.OfferEngine.DTO.request;

import com.example.freeMock.OfferEngine.Enums.OfferSection;
import com.example.freeMock.OfferEngine.Enums.OfferType;
import com.fasterxml.jackson.databind.JsonNode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SaveOfferDraftRequest {

    private String offerId;
    private String entityCode;
    private OfferType offerType;
    private OfferSection section;
    private JsonNode sectionData;
}
