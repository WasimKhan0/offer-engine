package com.example.freeMock.OfferEngine.DTO.response;

import java.time.Instant;

public class CreateOfferResponse extends SaveOfferDraftResponse {
    CreateOfferResponse(String offerId, String sectionSaved, String status, Stepper stepper, Instant savedAt, ErrorResponse error) {
        super(offerId, sectionSaved, status, stepper, savedAt, error);
    }
}
