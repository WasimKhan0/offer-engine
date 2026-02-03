package com.example.freeMock.OfferEngine.DTO.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SaveOfferDraftResponse {

    private String offerId;
    private String sectionSaved;
    private String status;
    private Stepper stepper;
    private Instant savedAt;
    private ErrorResponse error;

    @Data
    @Builder
    public static class Stepper {
        private String basicDetails;
        private String paymentOptions;
        private String offerRules;

    }

    @Data
    @Builder
    public static class ErrorResponse {
        private String code;
        private String message;
    }

}