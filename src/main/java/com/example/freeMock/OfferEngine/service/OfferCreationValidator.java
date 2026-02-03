package com.example.freeMock.OfferEngine.service;

import com.example.freeMock.OfferEngine.DTO.request.BasicDetailsSectionData;
import com.example.freeMock.OfferEngine.DTO.request.CreateBasicDetailsRequest;
import com.example.freeMock.OfferEngine.DTO.request.OfferRules.OfferRulesSectionData;
import com.example.freeMock.OfferEngine.DTO.request.OfferRules.RuleRequest;
import com.example.freeMock.OfferEngine.DTO.request.PaymentOptionsSectionData;
import com.example.freeMock.OfferEngine.DTO.request.SaveOfferDraftRequest;
import com.example.freeMock.OfferEngine.Enums.OfferErrorCode;
import com.example.freeMock.OfferEngine.Enums.OfferSection;
import com.example.freeMock.OfferEngine.Enums.OfferType;
import com.example.freeMock.OfferEngine.dao.OfferDao;
import com.example.freeMock.OfferEngine.exceptions.BusinessException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

@Component
public class OfferCreationValidator {

    @Autowired
    private OfferDao offerDao;

    public void validateBasicDetails(CreateBasicDetailsRequest createOfferRequest, BasicDetailsSectionData details) {
        if (createOfferRequest.getOfferType().equals(OfferType.PROMO)) {

            if (ObjectUtils.isEmpty(details.getOfferCode())) {
                throw new BusinessException(
                        OfferErrorCode.BASIC_DETAILS_MISSING_CODE.code(),
                        OfferErrorCode.BASIC_DETAILS_MISSING_CODE.message(),
                        OfferErrorCode.BASIC_DETAILS_MISSING_CODE.userMessage()
                );
            }

        } else if (createOfferRequest.getOfferType().equals(OfferType.INSTANT_DISCOUNT)) {
            if (!ObjectUtils.isEmpty(details.getOfferCode())) {
                throw new BusinessException(
                        OfferErrorCode.INVALID_REQUEST.code(),
                        OfferErrorCode.INVALID_REQUEST.message(),
                        OfferErrorCode.INVALID_REQUEST.userMessage()
                );
            }
        }


        boolean offerExists = offerDao.getByOfferCode(details.getOfferCode());
        if (offerExists) {
            throw new BusinessException(
                    OfferErrorCode.DUPLICATE_OFFER_CODE.code(),
                    OfferErrorCode.DUPLICATE_OFFER_CODE.message(),
                    OfferErrorCode.DUPLICATE_OFFER_CODE.userMessage()
            );
        }


    }

    public void validatePaymentOptions(SaveOfferDraftRequest request, PaymentOptionsSectionData data) {
        // 1. Offer ID mandatory
        if (request.getOfferId() == null || request.getOfferId().isBlank()) {
            throw new BusinessException(
                    OfferErrorCode.OFFER_ID_MISSING_CODE.code(),
                    OfferErrorCode.OFFER_ID_MISSING_CODE.message(),
                    OfferErrorCode.OFFER_ID_MISSING_CODE.userMessage()
            );
        }

        // 2. Offer ID must exist
        if (!offerDao.existsByOfferId(request.getOfferId())) {
            throw new BusinessException(
                    OfferErrorCode.INVALID_OFFER_ID.code(),
                    OfferErrorCode.INVALID_OFFER_ID.message(),
                    OfferErrorCode.INVALID_OFFER_ID.userMessage()
            );
        }

        // 3. Payment conditions mandatory
        if (data.getPaymentConditions() == null || data.getPaymentConditions().isEmpty()) {
            throw new BusinessException(
                    OfferErrorCode.PAYMENT_OPTIONS_MISSING_CODE.code(),
                    OfferErrorCode.PAYMENT_OPTIONS_MISSING_CODE.message(),
                    OfferErrorCode.PAYMENT_OPTIONS_MISSING_CODE.userMessage()
            );
        }
    }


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
