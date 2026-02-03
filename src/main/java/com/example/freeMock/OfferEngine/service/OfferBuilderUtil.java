package com.example.freeMock.OfferEngine.service;

import com.example.freeMock.OfferEngine.DTO.request.BasicDetailsSectionData;
import com.example.freeMock.OfferEngine.DTO.request.CreateBasicDetailsRequest;
import com.example.freeMock.OfferEngine.DTO.request.OfferRules.OfferRulesSectionData;
import com.example.freeMock.OfferEngine.DTO.request.OfferRules.RuleRequest;
import com.example.freeMock.OfferEngine.DTO.request.PaymentOptionsSectionData;
import com.example.freeMock.OfferEngine.DTO.request.mediaAssetRequest.MediaSectionData;
import com.example.freeMock.OfferEngine.DTO.response.SaveOfferDraftResponse;
import com.example.freeMock.OfferEngine.Entity.Offer;
import com.example.freeMock.OfferEngine.Entity.OfferPaymentCondition;
import com.example.freeMock.OfferEngine.Entity.OfferRule;
import com.example.freeMock.OfferEngine.Enums.OfferSection;
import com.example.freeMock.OfferEngine.Enums.OfferStatus;
import com.example.freeMock.OfferEngine.model.OfferMetadata;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;
import com.google.common.hash.Hashing;


import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.*;

@Component
public class OfferBuilderUtil {
    private final ObjectMapper objectMapper;

    public OfferBuilderUtil(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }


    public Offer buildOrUpdateOffer(Offer existingOffer, CreateBasicDetailsRequest request, BasicDetailsSectionData details, String user, String offerCode) throws JsonProcessingException {
        Offer offer = existingOffer;

        if (offer == null) {
            offer = Offer.builder()
                    .offerId(offerCode)
                     .type(request.getOfferType())
                    .status(OfferStatus.DRAFT)
                    .build();
        }
        offer.setOwnerEntity(details.getOwnerEntity());
        offer.setTitle(details.getOfferTitle());
        offer.setCode(details.getOfferCode());
        offer.setUpdatedBy(user);
        offer.setCreatedBy(user);


        OfferMetadata metadata = new OfferMetadata();
        metadata.setDescription(details.getOfferDescription());
        metadata.setTermsAndConditions(details.getTermsAndConditions());

        if (details.getMedia() != null) {
            MediaSectionData mediaMetadata = new MediaSectionData();
            mediaMetadata.setLogo(details.getMedia().getLogo());
            mediaMetadata.setBanners(details.getMedia().getBanners());
            metadata.setMedia(mediaMetadata);
        }

        offer.setMetadata(objectMapper.writeValueAsString(metadata));
        return offer;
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
    public SaveOfferDraftResponse buildPaymentOptionsResponse(String offerId) {
        SaveOfferDraftResponse.Stepper stepper = SaveOfferDraftResponse.Stepper.builder()
                .basicDetails("COMPLETED")
                .paymentOptions("COMPLETED")
                .offerRules("PENDING")
                .build();

        return SaveOfferDraftResponse.builder()
                .offerId(offerId)
                .sectionSaved("PAYMENT_OPTIONS")
                .status(OfferStatus.DRAFT.name())
                .stepper(stepper)
                .savedAt(Instant.now())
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

    public static SaveOfferDraftResponse offerRulesResponse(String offerId) {

        SaveOfferDraftResponse.Stepper stepper =
                SaveOfferDraftResponse.Stepper.builder()
                        .basicDetails("COMPLETED")
                        .paymentOptions("COMPLETED")
                        .offerRules("COMPLETED")
                        .build();

        return SaveOfferDraftResponse.builder()
                .offerId(offerId)
                .sectionSaved("OFFER_RULES")
                .status(OfferStatus.DRAFT.name())
                .stepper(stepper)
                .savedAt(Instant.now())
                .error(null)
                .build();
    }

    public String generateOfferCode(String offerType, String offerIdentifier){
       return generateId(offerType,offerIdentifier);

    }

    public String generateId(String type, String identifier) {
        return generateUniqueId(type, identifier);
    }

    public  String generateUniqueId(String type, String identifier){
        String entity = type.substring(0, 3);
        String codeHash = Hashing.sha256().hashString(System.currentTimeMillis() + identifier, StandardCharsets.UTF_8).toString();
        return entity + codeHash.substring(0, 10);
    }


}
