//package com.example.freeMock.OfferEngine.HandlerImpl;
//
//
//import com.example.freeMock.OfferEngine.DTO.request.basicDetails.BaseBasicDetailsRequest;
//import com.example.freeMock.OfferEngine.DTO.request.CreateBasicDetailsRequest;
//import com.example.freeMock.OfferEngine.DTO.request.OfferRequest;
//import com.example.freeMock.OfferEngine.Entity.Offer;
//import com.example.freeMock.OfferEngine.Enums.OfferSection;
//import com.example.freeMock.OfferEngine.dao.OfferDao;
////import com.example.freeMock.OfferEngine.iFeeEngine.OfferSectionHandler;
//import com.example.freeMock.OfferEngine.service.OfferBuilderUtil;
//import com.example.freeMock.OfferEngine.service.OfferCreationValidator;
//import com.example.freeMock.OfferEngine.service.OfferCreationService;
//import com.fasterxml.jackson.core.JsonProcessingException;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Lazy;
//import org.springframework.stereotype.Component;
//
//import java.util.UUID;
//
//@Slf4j
//@Component
//@RequiredArgsConstructor
//    public class BasicDetailsSectionHandler implements OfferSectionHandler<BaseBasicDetailsRequest> {
//
//    private final OfferCreationValidator offerValidator;
//    private final OfferBuilderUtil offerBuilderUtil;
//    private final OfferDao offerDao;
//
//    @Autowired
//    public void setOfferDraftService(@Lazy OfferCreationService offerDraftService) {
//    }
//
//    @Override
//    public OfferSection supports() {
//        return OfferSection.BASIC_DETAILS;
//    }
//
//    @Override
//    public Class<BaseBasicDetailsRequest> getSectionDataClass() {
//        return BaseBasicDetailsRequest.class;
//    }
//
//
//
////    @Override
////    public SaveOfferDraftResponse handleCreate(OfferRequest request, BaseBasicDetailsRequest sectionData, String user) throws JsonProcessingException {
////
////        CreateBasicDetailsRequest basicDetailsRequest = (CreateBasicDetailsRequest) request;
////        log.info("Handling basic details creation for offer type: {}", basicDetailsRequest.getOfferType());
////
////        //generate offer code
////        //todo: rename to offer id
////        String offerCode = offerBuilderUtil.generateOfferCode(basicDetailsRequest.getOfferType().toString(), UUID.randomUUID().toString());
////
////        // Validate basic details section data
////        offerValidator.validateBasicDetails(basicDetailsRequest, sectionData);
////
////        // Build or update offer entity
////        Offer offer = offerBuilderUtil.buildOrUpdateOffer(null, basicDetailsRequest, sectionData, user, offerCode);
////
////        // Save offer
////        offerDao.save(offer);
////
////        // Build and return response
////        return offerBuilderUtil.buildBasicDetailsResponse(offer);
////    }
//
////    @Override
////    public SaveOfferDraftResponse handleUpdate(SaveOfferDraftRequest request, BaseBasicDetailsRequest sectionData, String user) throws JsonProcessingException {
////
//////        // Fetch existing offer if updating
//////        Offer existingOffer = null;
//////        if (!ObjectUtils.isEmpty(request.getOfferId())) {
//////            existingOffer = offerDao.getByOfferId(request.getOfferId()).orElseThrow(() -> new IllegalArgumentException("Offer not found"));
//////        }
//////
//////        // Validate
//////        offerValidator.validateBasicDetails(existingOffer != null ? existingOffer : Offer.builder().offerType(request.getOfferType()).build(), sectionData);
//////
//////        // Build or update offer entity
//////        Offer offer = offerBuilderUtil.buildOrUpdateOffer(existingOffer, request, sectionData, user);
//////        // Save offer
//////        offerDao.save(offer);
//////
//////        // Build and return response
//////        return offerBuilderUtil.buildBasicDetailsResponse(offer);
////        return null;
////    }
//
//
//}
