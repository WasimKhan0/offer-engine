package com.example.freeMock.OfferEngine.DTO.request;

import com.example.freeMock.OfferEngine.Enums.OfferSection;
import com.fasterxml.jackson.databind.JsonNode;
import com.sun.istack.NotNull;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class CreatePaymentOptionsRequest implements OfferRequest {
    @NotBlank(message = "Offer ID is required")
    private String offerId;
//   @ValidOfferSection(expected = OfferSection.PAYMENT_OPTIONS) // ✅ Different validation
    private OfferSection section;

     private JsonNode sectionData;
}
