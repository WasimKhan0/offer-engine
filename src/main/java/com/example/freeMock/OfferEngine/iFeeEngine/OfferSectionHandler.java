//package com.example.freeMock.OfferEngine.iFeeEngine;
//
//import com.example.freeMock.OfferEngine.DTO.request.CreateBasicDetailsRequest;
//import com.example.freeMock.OfferEngine.DTO.request.OfferRequest;
//import com.example.freeMock.OfferEngine.DTO.request.SaveOfferDraftRequest;
//import com.example.freeMock.OfferEngine.DTO.response.SaveOfferDraftResponse;
//import com.example.freeMock.OfferEngine.Enums.OfferSection;
//import com.fasterxml.jackson.core.JsonProcessingException;
///**
// * Generic handler interface for offer section operations.
// * Each section (Basic Details, Payment Options, Offer Rules) will have its own implementation.
// *
// * @param <T> The specific section data DTO type
// */
//public interface OfferSectionHandler<T> {
//    /**
//     * Returns the section type this handler supports
//     */
//    OfferSection supports();
//
//    /**
//     * Returns the class type of the section data DTO
//     */
//    Class<T> getSectionDataClass();
//
////    // Handle create operation implemented only for Basic Details section
////    default SaveOfferDraftResponse handleCreate(CreateOfferRequest request, T sectionData, String user)throws JsonProcessingException  {
////       throw new RuntimeException();
////    }
//
//    /**
//     * Handles the creation of a specific offer section
//     *
//     * @param request The create offer request
//     * @param sectionData The typed section-specific data
//     * @param user The user performing the operation
//     * @return SaveOfferDraftResponse containing offer ID and status
//     * @throws JsonProcessingException if JSON processing fails
//     */
//    SaveOfferDraftResponse handleCreate(
//            OfferRequest request,
//            T sectionData,
//            String user
//    ) throws JsonProcessingException;
//
//    //Handle update operation (for all sections)
//    SaveOfferDraftResponse handleUpdate(SaveOfferDraftRequest request, T sectionData, String user) throws JsonProcessingException;
//}
//
