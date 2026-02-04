package com.example.freeMock.OfferEngine.DTO.response;

import com.example.freeMock.OfferEngine.Enums.OfferStatus;
import com.example.freeMock.OfferEngine.Enums.OfferType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BasicDetailsResponse {

    private String offerId;
    private OfferType offerType;
    private String offerCode; // Null for Instant Discount
    private String offerTitle;
    private OfferStatus status;
    private Date createdAt;
    private StepperStatus stepper;


    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class StepperStatus {
        private SectionStatus basicDetails;
        private SectionStatus paymentOptions;
        private SectionStatus offerRules;
    }

    public enum SectionStatus {
        PENDING,
        COMPLETED,
        IN_PROGRESS
    }
}
