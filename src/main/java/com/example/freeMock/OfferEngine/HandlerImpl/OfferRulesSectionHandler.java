//package com.example.freeMock.OfferEngine.HandlerImpl;
//
//
//import com.example.freeMock.OfferEngine.DTO.request.CreateBasicDetailsRequest;
//import com.example.freeMock.OfferEngine.DTO.request.OfferRequest;
//import com.example.freeMock.OfferEngine.DTO.request.OfferRules.OfferRulesSectionData;
//import com.example.freeMock.OfferEngine.DTO.request.SaveOfferDraftRequest;
//import com.example.freeMock.OfferEngine.DTO.response.SaveOfferDraftResponse;
//import com.example.freeMock.OfferEngine.Entity.OfferRule;
//import com.example.freeMock.OfferEngine.Enums.OfferSection;
//import com.example.freeMock.OfferEngine.dao.OfferRuleDao;
//import com.example.freeMock.OfferEngine.iFeeEngine.OfferSectionHandler;
//import com.example.freeMock.OfferEngine.service.OfferBuilderUtil;
//import com.example.freeMock.OfferEngine.service.OfferCreationValidator;
//import com.fasterxml.jackson.core.JsonProcessingException;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import lombok.RequiredArgsConstructor;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Lazy;
//import org.springframework.stereotype.Component;
//
//import javax.transaction.Transactional;
//import java.util.List;
//
//@Component
//@RequiredArgsConstructor
//public class OfferRulesSectionHandler implements OfferSectionHandler<OfferRulesSectionData> {
//
//    @Lazy
//    @Autowired
//    private final OfferRuleDao offerRuleDao;
//
//     private final ObjectMapper objectMapper;
//    private final OfferCreationValidator validator;
//
//    @Override
//    public OfferSection supports() {
//        return OfferSection.OFFER_RULES;
//    }
//
//    @Override
//    public Class<OfferRulesSectionData> getSectionDataClass() {
//         return OfferRulesSectionData.class;
//    }
//
//    @Override
//    public SaveOfferDraftResponse handleCreate(OfferRequest request, OfferRulesSectionData sectionData, String user) throws JsonProcessingException {
//        return null;
//    }
//
//    @Override
//    @Transactional
//    public SaveOfferDraftResponse handleUpdate(SaveOfferDraftRequest request, OfferRulesSectionData sectionData, String user) {
//
//        //1. validate offer id
//        validator.validateOfferRules(sectionData, request.getOfferId());
//
//        // 2 Delete existing rules
//        offerRuleDao.deleteByOfferId(request.getOfferId());
//
//        // 3️ Build & save entities
//        List<OfferRule> entities = OfferBuilderUtil.buildOfferRules(
//                request.getOfferId(),
//                sectionData,
//                objectMapper,
//                user
//        );
//
//        offerRuleDao.saveAll(entities);
//
//        // 4 Response
//        return OfferBuilderUtil.offerRulesResponse(request.getOfferId());
//    }
//
//}
//
