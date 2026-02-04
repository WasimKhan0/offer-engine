package com.example.freeMock.OfferEngine.service;

import com.example.freeMock.OfferEngine.DTO.request.basicDetails.BasicDetailsRequest;
import com.example.freeMock.OfferEngine.DTO.request.OfferRules.OfferRulesSectionData;
import com.example.freeMock.OfferEngine.DTO.request.OfferRules.RuleRequest;
import com.example.freeMock.OfferEngine.DTO.request.basicDetails.InstantDiscountBasicDetailsRequest;
import com.example.freeMock.OfferEngine.DTO.request.basicDetails.PromoBasicDetailsRequest;
//import com.example.freeMock.OfferEngine.DTO.request.SaveOfferDraftRequest;
import com.example.freeMock.OfferEngine.Enums.OfferErrorCode;
import com.example.freeMock.OfferEngine.Enums.OfferSection;
import com.example.freeMock.OfferEngine.dao.OfferDao;
import com.example.freeMock.OfferEngine.exceptions.BusinessException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

@Slf4j
@Component
public class OfferCreationValidator {

    @Autowired
    private OfferDao offerDao;
//
//    public void validateBasicDetails(CreateBasicDetailsRequest request) {
//        if (request.getOfferType().equals(OfferType.PROMO)) {
//
//            if (ObjectUtils.isEmpty(request.getOfferCode())) {
//                throw new BusinessException(
//                        OfferErrorCode.BASIC_DETAILS_MISSING_CODE.code(),
//                        OfferErrorCode.BASIC_DETAILS_MISSING_CODE.message(),
//                        OfferErrorCode.BASIC_DETAILS_MISSING_CODE.userMessage()
//                );
//            }
//
//        } else if (createOfferRequest.getOfferType().equals(OfferType.INSTANT_DISCOUNT)) {
//            if (!ObjectUtils.isEmpty(details.getOfferCode())) {
//                throw new BusinessException(
//                        OfferErrorCode.INVALID_REQUEST.code(),
//                        OfferErrorCode.INVALID_REQUEST.message(),
//                        OfferErrorCode.INVALID_REQUEST.userMessage()
//                );
//            }
//        }
//
//
//        boolean offerExists = offerDao.getByOfferCode(details.getOfferCode());
//        if (offerExists) {
//            throw new BusinessException(
//                    OfferErrorCode.DUPLICATE_OFFER_CODE.code(),
//                    OfferErrorCode.DUPLICATE_OFFER_CODE.message(),
//                    OfferErrorCode.DUPLICATE_OFFER_CODE.userMessage()
//            );
//        }
//
//
//    }


    /**
     * Validates basic details with type-specific rules
     */
    public void validateBasicDetails(BasicDetailsRequest request) {

        // Validate Promo-specific fields
        if (request instanceof PromoBasicDetailsRequest) {
            validatePromoCode((PromoBasicDetailsRequest) request);
        }

        log.info("Basic details validation successful for: {}", request.getOfferTitle());
    }

    private void validatePromoCode(PromoBasicDetailsRequest request) {
        String offerCode = request.getOfferCode();

        if (ObjectUtils.isEmpty(offerCode)) {
            throw new BusinessException(
                    OfferErrorCode.BASIC_DETAILS_MISSING_CODE.code(),
                    OfferErrorCode.BASIC_DETAILS_MISSING_CODE.message(),
                    "Offer code is required for Promo offers"
            );
        }

        // Check for duplicate
        if (offerDao.getByOfferCode(offerCode)) {
            throw new BusinessException(
                    OfferErrorCode.DUPLICATE_OFFER_CODE.code(),
                    OfferErrorCode.DUPLICATE_OFFER_CODE.message(),
                    String.format("Offer code '%s' already exists", offerCode)
            );
        }
    }

    /**
     * Validates Promo-specific fields
     */
    private void validatePromoSpecificFields(PromoBasicDetailsRequest request) {

        // Offer code is mandatory for PROMO (already validated by @NotBlank)
        String offerCode = request.getOfferCode();

        if (ObjectUtils.isEmpty(offerCode)) {
            throw new BusinessException(
                    OfferErrorCode.BASIC_DETAILS_MISSING_CODE.code(),
                    OfferErrorCode.BASIC_DETAILS_MISSING_CODE.message(),
                    OfferErrorCode.BASIC_DETAILS_MISSING_CODE.userMessage()
            );
        }

        // Check for duplicate offer code
        boolean offerExists = offerDao.getByOfferCode(offerCode);
        if (offerExists) {
            throw new BusinessException(
                    OfferErrorCode.DUPLICATE_OFFER_CODE.code(),
                    OfferErrorCode.DUPLICATE_OFFER_CODE.message(),
                    String.format("Offer code '%s' already exists", offerCode)
            );
        }

        log.debug("Promo validation passed for code: {}", offerCode);
    }

    /**
     * Validates Instant Discount-specific fields
     */
    private void validateInstantDiscountSpecificFields(InstantDiscountBasicDetailsRequest request) {
        // For instant discount, offer code should NOT be provided by user
        // (It's system-generated, but the DTO doesn't have this field, so nothing to validate)

        log.debug("Instant Discount validation passed for title: {}", request.getOfferTitle());
    }



//
//
//    public void validatePaymentOptions(SaveOfferDraftRequest request, PaymentOptionsSectionData data) {
//        // 1. Offer ID mandatory
//        if (request.getOfferId() == null || request.getOfferId().isBlank()) {
//            throw new BusinessException(
//                    OfferErrorCode.OFFER_ID_MISSING_CODE.code(),
//                    OfferErrorCode.OFFER_ID_MISSING_CODE.message(),
//                    OfferErrorCode.OFFER_ID_MISSING_CODE.userMessage()
//            );
//        }
//
//        // 2. Offer ID must exist
//        if (!offerDao.existsByOfferId(request.getOfferId())) {
//            throw new BusinessException(
//                    OfferErrorCode.INVALID_OFFER_ID.code(),
//                    OfferErrorCode.INVALID_OFFER_ID.message(),
//                    OfferErrorCode.INVALID_OFFER_ID.userMessage()
//            );
//        }
//
//        // 3. Payment conditions mandatory
//        if (data.getPaymentConditions() == null || data.getPaymentConditions().isEmpty()) {
//            throw new BusinessException(
//                    OfferErrorCode.PAYMENT_OPTIONS_MISSING_CODE.code(),
//                    OfferErrorCode.PAYMENT_OPTIONS_MISSING_CODE.message(),
//                    OfferErrorCode.PAYMENT_OPTIONS_MISSING_CODE.userMessage()
//            );
//        }
//    }


    public void validateOfferId(String offerId, OfferSection section) {

        if (offerId == null ||
                offerId.isBlank() ||
                "null".equalsIgnoreCase(offerId)) {

            throw new IllegalArgumentException(
                    "offer_id is mandatory for " + section + " section");
        }
    }

    public void validateOfferRules(OfferRulesSectionData data, String offerId) {

        validateOfferId(offerId, OfferSection.OFFER_RULES);
        if (data == null ||
                data.getRules() == null ||
                data.getRules().isEmpty()) {

            throw new IllegalArgumentException("rules cannot be empty");
        }
        for (RuleRequest rule : data.getRules()) {
            validateRule(rule);
        }
    }

    private void validateRule(RuleRequest rule) {

        if (rule == null) {
            throw new IllegalArgumentException("rule cannot be null");
        }

        if (rule.getRuleType() == null ||
                rule.getRuleValue() == null ||
                rule.getRuleValue().getValue() == null) {

            throw new IllegalArgumentException(
                    "rule type, status and value are mandatory");
        }
    }

    private void requireNonNull(Object value, String field) {
        if (value == null) {
            throw new IllegalArgumentException(field + " is mandatory");
        }
    }

}
