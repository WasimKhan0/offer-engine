package com.example.freeMock.OfferEngine.service;

import com.example.freeMock.OfferEngine.DTO.request.OfferRules.OfferRulesSectionData;
import com.example.freeMock.OfferEngine.DTO.request.OfferRules.RuleRequest;
import com.example.freeMock.OfferEngine.DTO.request.basicDetails.BasicDetailsRequest;
import com.example.freeMock.OfferEngine.DTO.request.basicDetails.PromoBasicDetailsRequest;
import com.example.freeMock.OfferEngine.DTO.request.mediaAssetRequest.MediaResponse;
import com.example.freeMock.OfferEngine.DTO.request.paymentOptions.PaymentOptionsSectionData;
import com.example.freeMock.OfferEngine.DTO.response.SaveOfferDraftResponse;
import com.example.freeMock.OfferEngine.Entity.Offer;
import com.example.freeMock.OfferEngine.Entity.OfferPaymentCondition;
import com.example.freeMock.OfferEngine.Entity.OfferRule;
import com.example.freeMock.OfferEngine.Enums.OfferSection;
import com.example.freeMock.OfferEngine.Enums.OfferStatus;
import com.example.freeMock.OfferEngine.model.OfferMetadata;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.hash.Hashing;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Component
public class OfferBuilderUtil {
    private final ObjectMapper objectMapper;

    public OfferBuilderUtil(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    /**
     * Builds offer entity with complete metadata including media references
     *
     * @param request           The basic details request
     * @param mediaDataWithIds  Media data with generated media IDs
     * @param user              User creating the offer
     * @param offerId           Generated offer ID
     * @param offerCode         Offer code (user-provided or system-generated)
     * @return Constructed Offer entity
     * @throws JsonProcessingException if metadata serialization fails
     */
    public Offer buildOffer(
            BasicDetailsRequest request,
            MediaResponse mediaDataWithIds,
            String user,
            String offerId,
            String offerCode) throws JsonProcessingException {

        // Build metadata with media IDs
        OfferMetadata metadata = buildMetadata(request, mediaDataWithIds);
        String metadataJson = objectMapper.writeValueAsString(metadata);

        log.debug("Built offer metadata - offerId: {}, metadata length: {}", offerId, metadataJson.length());

        // Build and return offer entity
        return Offer.builder()
                .offerId(offerId)
                .title(request.getOfferTitle())
                .type(request.getOfferType())
                .code(offerCode)
                .status(OfferStatus.DRAFT)
                .ownerEntity(request.getEntityCode())
                .metadata(metadataJson)
                .startTime(request.getStartDate())
                .endTime(request.getEndDate())
                .build();
    }

    /**
     * Builds offer metadata from request
     */
    private OfferMetadata buildMetadata(BasicDetailsRequest request, MediaResponse mediaDataWithIds) {
        OfferMetadata metadata = new OfferMetadata();
        metadata.setDescription(request.getOfferDescription());
        metadata.setTermsAndConditions(request.getTermsAndConditions());

        // Set media if present
        if (request.getMedia() != null) {
            metadata.setMedia(request.getMedia());
        }

        // Set offer code in metadata for PROMO (for easy retrieval)
        if (request instanceof PromoBasicDetailsRequest) {
            PromoBasicDetailsRequest promoRequest = (PromoBasicDetailsRequest) request;
//            metadata.setOfferCode(promoRequest.getOfferCode());
        }

        return metadata;
    }


    public SaveOfferDraftResponse buildBasicDetailsResponse(Offer offer) {
        SaveOfferDraftResponse.Stepper stepper = SaveOfferDraftResponse.Stepper.builder()
                .basicDetails("COMPLETED")
                .paymentOptions("PENDING")
                .offerRules("PENDING")
                .build();

        return SaveOfferDraftResponse.builder()
                .offerId(offer.getOfferId())
                .sectionSaved(OfferSection.BASIC_DETAILS.toString())
                .status(offer.getStatus().name())
                .stepper(stepper)
                .error(null)
                .build();
    }

    public List<OfferPaymentCondition> buildPaymentDetailsEntity(PaymentOptionsSectionData data, String offerId, String user, ObjectMapper objectMapper) {
        List<OfferPaymentCondition> entities = new ArrayList<>();

        for (PaymentOptionsSectionData.PaymentCondition pc : data.getPaymentConditions()) {
            String jsonValue;
            try {
                jsonValue = objectMapper.writeValueAsString(pc.getConditionValue());
            } catch (JsonProcessingException e) {
                throw new IllegalArgumentException("Invalid condition_value JSON", e);
            }

            entities.add(
                    OfferPaymentCondition.builder()
                            .offerId(offerId)
                            .paymentMode(pc.getPaymentMode())
                            .conditionType(pc.getConditionType())
                            .conditionValue(jsonValue)
                            .build()
            );
        }
        return entities;
    }

    public static List<OfferRule> buildOfferRules(
            String offerId,
            OfferRulesSectionData data,
            ObjectMapper objectMapper,
            String user
    ) {
        List<OfferRule> entities = new ArrayList<>();

        for (RuleRequest rule : data.getRules()) {

            String ruleValueJson;
            try {
                ruleValueJson = objectMapper.writeValueAsString(rule.getRuleValue());
            } catch (Exception e) {
                throw new IllegalArgumentException("Invalid rule value JSON", e);
            }

            entities.add(
                    OfferRule.builder()
                            .offerId(offerId)
                            .type(rule.getRuleType())
                            .value(ruleValueJson)
                            .build()
            );
        }

        return entities;
    }


    public String generateOfferId(String offerType, String offerIdentifier) {
        return generateId(offerType, offerIdentifier);

    }

    public String generateId(String type, String identifier) {
        return generateUniqueId(type, identifier);
    }

    public String generateUniqueId(String type, String identifier) {
        String entity = type.substring(0, 3);
        String codeHash = Hashing.sha256().hashString(System.currentTimeMillis() + identifier, StandardCharsets.UTF_8).toString();
        return entity + codeHash.substring(0, 10);
    }


}
