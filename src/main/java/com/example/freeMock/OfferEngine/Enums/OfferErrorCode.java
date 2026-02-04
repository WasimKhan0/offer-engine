package com.example.freeMock.OfferEngine.Enums;

public enum OfferErrorCode {
    BASIC_DETAILS_MISSING_CODE("OFFER-1001", "Offer code is mandatory for PROMO offers", "Please provide a valid offer code"),
    PAYMENT_OPTIONS_MISSING_CODE("OFFER-1002", "Payment conditions are missing for the offer", "Please add at least one payment condition"),
    OFFER_ID_MISSING_CODE("OFFER-1003", "Offer ID is required but not provided", "Offer ID is missing"),
    RULES_MISSING_CODE("OFFER-1004", "Offer rules list is empty or missing", "Please add at least one offer rule"),
    INVALID_RULE_CODE("OFFER-1005", "Invalid rule data found in request", "One or more offer rules are invalid"),
    INVALID_OFFER_ID("OFFER-1007", "Offer ID does not exist or is inactive", "The selected offer is not available"),
    UNSUPPORTED_SECTION("OFFER-1008", "Unsupported section provided in request", "This section is not supported"),
    INVALID_SECTION_TYPE("OFFER-1009", "Section type is invalid or mismatched", "Invalid section provided"),
    DUPLICATE_OFFER_CODE("OFFER-1010", "Offer code already exists for the merchant", "This offer code is already in use"),
    INVALID_REQUEST("OFFER-1011", "Offer code must be null or empty for INSTANT_DISCOUNT offers", "Offer code is not required for instant discount offers"),
    MEDIA_ASSET_CREATION_FAILED("OFFER-1012","",""),
    OFFER_CODE_GENERATION_FAILED("OFFER-1013","","");
    private final String code;
    private final String message;
    private final String userMessage;

    OfferErrorCode(String code, String message, String userMessage) {
        this.code = code;
        this.message = message;
        this.userMessage = userMessage;
    }
    public String code() { return code; }
    public String message() { return message; }
    public String userMessage() { return userMessage; }
}