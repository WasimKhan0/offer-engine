//package com.example.freeMock.OfferEngine.HandlerImpl;
//
//
//import com.example.freeMock.OfferEngine.DTO.request.OfferRequest;
//import com.example.freeMock.OfferEngine.DTO.request.paymentOptions.PaymentOptionsSectionData;
//import com.example.freeMock.OfferEngine.DTO.request.SaveOfferDraftRequest;
//import com.example.freeMock.OfferEngine.DTO.response.SaveOfferDraftResponse;
//import com.example.freeMock.OfferEngine.Entity.OfferPaymentCondition;
//import com.example.freeMock.OfferEngine.Enums.OfferSection;
//import com.example.freeMock.OfferEngine.dao.OfferPaymentConditionDao;
//import com.example.freeMock.OfferEngine.iFeeEngine.OfferSectionHandler;
//import com.example.freeMock.OfferEngine.service.OfferBuilderUtil;
//import com.example.freeMock.OfferEngine.service.OfferCreationService;
//import com.example.freeMock.OfferEngine.service.OfferCreationValidator;
//import com.fasterxml.jackson.core.JsonProcessingException;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import lombok.RequiredArgsConstructor;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Lazy;
//import org.springframework.stereotype.Component;
//
//import java.util.List;
//
//@Component
//@RequiredArgsConstructor
//public class PaymentOptionsSectionHandler implements OfferSectionHandler<PaymentOptionsSectionData> {
//
//    @Lazy
//    @Autowired
//    private OfferCreationService offerDraftService;
//    private final ObjectMapper objectMapper;
//    private final OfferCreationValidator validator;
//    private final OfferBuilderUtil offerBuilderUtil;
//    private final OfferPaymentConditionDao offerPaymentConditionDao;
//    @Override
//    public OfferSection supports() {
//        return OfferSection.PAYMENT_OPTIONS;
//    }
//
//    @Override
//    public Class<PaymentOptionsSectionData> getSectionDataClass() {
//         return PaymentOptionsSectionData.class;
//    }
//
//    @Override
//    public SaveOfferDraftResponse handleCreate(OfferRequest request, PaymentOptionsSectionData sectionData, String user) throws JsonProcessingException {
//        return null;
//    }
//
//    @Override
//    public SaveOfferDraftResponse handleUpdate(
//            SaveOfferDraftRequest request,
//            PaymentOptionsSectionData data,
//            String user
//    ) {
//        validator.validatePaymentOptions(request, data);
//
//        List<OfferPaymentCondition> entities = offerBuilderUtil.buildPaymentDetailsEntity(data, request.getOfferId(), user, objectMapper);
//
//        offerPaymentConditionDao.deleteByOfferId(request.getOfferId());
//        offerPaymentConditionDao.saveAll(entities);
//
//        return offerBuilderUtil.buildPaymentOptionsResponse(request.getOfferId());
//    }
//
//}
//
