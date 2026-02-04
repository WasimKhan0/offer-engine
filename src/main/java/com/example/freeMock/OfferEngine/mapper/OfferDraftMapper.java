//package com.example.freeMock.OfferEngine.mapper;
//
//import com.example.freeMock.OfferEngine.DTO.request.basicDetails.BaseBasicDetailsRequest;
//import com.example.freeMock.OfferEngine.DTO.request.OfferRules.OfferRulesSectionData;
//import com.example.freeMock.OfferEngine.DTO.request.paymentOptions.PaymentOptionsSectionData;
//import com.example.freeMock.OfferEngine.DTO.request.SaveOfferDraftRequest;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import org.mapstruct.Mapper;
//
//import java.util.Map;
//
//
//@Mapper(componentModel = "spring")
//public interface OfferDraftMapper {
//
//
//    BaseBasicDetailsRequest toBasicDetailsSectionDto(Map<String,Object> data);
//
//    default PaymentOptionsSectionData toPaymentOptions(
//            SaveOfferDraftRequest request,
//            ObjectMapper objectMapper
//    ) {
//        return objectMapper.convertValue(
//                request.getSectionData(),
//                PaymentOptionsSectionData.class
//        );
//    }
//
//    default BaseBasicDetailsRequest toBasicDetails(
//            SaveOfferDraftRequest request,
//            ObjectMapper objectMapper
//    ) {
//        return objectMapper.convertValue(
//                request.getSectionData(),
//                BaseBasicDetailsRequest.class
//        );
//    }
//
//    default OfferRulesSectionData toOfferRules(
//            SaveOfferDraftRequest request,
//            ObjectMapper objectMapper
//    ) {
//        return objectMapper.convertValue(
//                request.getSectionData(),
//                OfferRulesSectionData.class
//        );
//    }
//}
//
