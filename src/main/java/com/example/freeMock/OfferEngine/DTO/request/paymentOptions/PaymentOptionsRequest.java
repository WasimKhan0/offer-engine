//package com.example.freeMock.feeEngine.DTO.request;
//
//import com.example.freeMock.feeEngine.Enums.OfferSection;
//import com.example.freeMock.feeEngine.Enums.OfferType;
//import com.sun.istack.NotNull;
//import lombok.Data;
//import lombok.Getter;
//import lombok.Setter;
//
//import java.time.Instant;
//import java.util.List;
//
//@Data
//public class PaymentOptionsRequest {
//    private String offerId;        // null for first section
//    private String merchantId;
//    private OfferType offerType;
//
//    private OfferSection section;  // BASIC_DETAILS / PAYMENT_OPTIONS
//    private Object sectionData;
//
//    @Getter
//    @Setter
//    public static class BasicDetailsRequest {
//        private String offerTitle;
//        private String offerDescription;
//        private String offerCode;
//
//        @NotNull
//        private Instant startDate;
//
//        @NotNull
//        private Instant endDate;
//
//        private List<String> termsAndConditions;
//        private Boolean showBanner;
//        private List<String> bannerUrls;
//        private String logoUrl;
//    }
//}
