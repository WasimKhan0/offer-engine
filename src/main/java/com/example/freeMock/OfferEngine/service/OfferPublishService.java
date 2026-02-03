//package com.example.freeMock.OfferEngine.service;
//
// import com.example.freeMock.OfferEngine.Repository.OfferPaymentConditionRepository;
//import com.example.freeMock.OfferEngine.Repository.OfferRepository;
//import com.example.freeMock.OfferEngine.Repository.OfferRuleRepository;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Service;
//
//@Service
//@RequiredArgsConstructor
//@Slf4j
//public class OfferPublishService {
//     private final OfferRepository offerRepository;
//    private final OfferRuleRepository offerRuleRepository;
//    private final OfferPaymentConditionRepository offerPaymentConditionRepository;
//    private final ObjectMapper objectMapper;
////
////    @Transactional
////    public PublishOfferResponse publish(PublishOfferRequest request) {
////
////        OfferDraft draft = offerDraftRepository.findByOfferId(request.getOfferId())
////                .orElseThrow(() -> new IllegalArgumentException("Draft not found"));
////
////        JsonNode metadata = readMetadata(draft.getMetadata());
////        log.info("metadata: {}",metadata);
////        // 1️⃣ Validate all sections
////        validateSections(metadata);
////
////        // 2️⃣ BASIC DETAILS → Offer
////        BasicDetailsSectionData basic =
////                objectMapper.convertValue(metadata.get(OfferSection.BASIC_DETAILS.ordinal()), BasicDetailsSectionData.class);
////
////        Offer offer = Offer.builder()
////                .offerId(draft.getOfferId())
////                .merchantId(draft.getMerchantId())
////                .offerType(draft.getOfferType())
////                .title(basic.getOfferTitle())
////                .offerCode(basic.getOfferCode())
////                .status(OfferStatus.ACTIVE)
////                .metadata(metadata.get(OfferSection.BASIC_DETAILS.ordinal()).toString())
////                .build();
////
////        offerRepository.save(offer);
////
////        // 3️⃣ OFFER RULES
////        OfferRulesSectionData rulesData =
////                objectMapper.convertValue(metadata.get(OfferSection.OFFER_RULES.ordinal()), OfferRulesSectionData.class);
////
////        List<OfferRule> rules = rulesData.getRules().stream()
////                .map(r -> OfferRule.builder()
////                        .offerId(offer.getOfferId())
////                        .ruleType(r.getType())
////                        .status(r.getStatus())
////                        .ruleValue(writeJson(r.getValue()))
////                        .build())
////                .collect(Collectors.toList());
////
////        offerRuleRepository.saveAll(rules);
////
////        // 4️⃣ PAYMENT OPTIONS
////        PaymentOptionsSectionData paymentData =
////                objectMapper.convertValue(metadata.get(OfferSection.PAYMENT_OPTIONS.ordinal()), PaymentOptionsSectionData.class);
////
////        List<OfferPaymentCondition> pcs =
////                paymentData.getPaymentConditions().stream()
////                        .map(pc -> OfferPaymentCondition.builder()
//////                                .id(UUID.randomUUID().toString())
////                                .offerId(offer.getOfferId())
////                                .paymentMode(pc.getPaymentMode())
////                                .conditionType(pc.getConditionType())
////                                .conditionValue(writeJson(pc.getConditionValue()))
////                                .build())
////                        .collect(Collectors.toList());
////
////
////        offerPaymentConditionRepository.saveAll(pcs);
////
////        // 5️⃣ Mark draft as ACTIVE
////        draft.setStatus(OfferStatus.ACTIVE.toString());
////        offerDraftRepository.save(draft);
////
////        return PublishOfferResponse.builder()
////                .offerId(offer.getOfferId())
////                .status(OfferStatus.ACTIVE)
////                .publishedAt(new Date())
////                .build();
////    }
////
////    private void validateSections(JsonNode metadata) {
////        if (!metadata.has(OfferSection.BASIC_DETAILS.name()))
////            throw new IllegalArgumentException("BASIC_DETAILS missing");
////        if (!metadata.has(OfferSection.PAYMENT_OPTIONS.name()))
////            throw new IllegalArgumentException("PAYMENT_OPTIONS missing");
////        if (!metadata.has(OfferSection.OFFER_RULES.name()))
////            throw new IllegalArgumentException("OFFER_RULES missing");
////    }
////
////
////    private JsonNode readMetadata(String json) {
////        try {
////            return objectMapper.readTree(json);
////        } catch (Exception e) {
////            throw new IllegalArgumentException("Invalid draft metadata");
////        }
////    }
////
////
////    private String writeJson(Object value) {
////        try {
////            return objectMapper.writeValueAsString(value);
////        } catch (Exception e) {
////            throw new IllegalArgumentException("JSON serialization failed");
////        }
////    }
//
//}
