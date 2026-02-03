package com.example.freeMock.OfferEngine.service;

import com.example.freeMock.OfferEngine.DTO.request.CreateBasicDetailsRequest;
import com.example.freeMock.OfferEngine.DTO.request.OfferRequest;
import com.example.freeMock.OfferEngine.DTO.request.SaveOfferDraftRequest;
import com.example.freeMock.OfferEngine.DTO.response.SaveOfferDraftResponse;
import com.example.freeMock.OfferEngine.Factory.OfferSectionHandlerFactory;
import com.example.freeMock.OfferEngine.iFeeEngine.OfferSectionHandler;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class OfferCreationService {

    private final OfferSectionHandlerFactory handlerFactory;
    private final ObjectMapper objectMapper;

    public SaveOfferDraftResponse saveDraft(
            SaveOfferDraftRequest request,
            String user
    ) throws JsonProcessingException {
         OfferSectionHandler<?> handler =
                handlerFactory.getHandler(request.getSection());

        Object sectionDto = objectMapper.convertValue(
                request.getSectionData(),
                handler.getSectionDataClass()
        );

        return invokeUpdate(handler, request, sectionDto, user);
    }
//“For THIS handler, sectionDto is  <T> guarantee it by construction”
    @SuppressWarnings("unchecked")
    private <T> SaveOfferDraftResponse invokeUpdate(
            OfferSectionHandler<T> handler,
            SaveOfferDraftRequest request,
            Object sectionDto,
            String user
    ) throws JsonProcessingException {
        return handler.handleUpdate(request, (T) sectionDto, user);
    }

    @Transactional
    public SaveOfferDraftResponse createOfferSection(CreateBasicDetailsRequest request, String user) throws JsonProcessingException {

        log.info("Creating offer section: {}", request.getSection());

        // Get appropriate handler from factory
        OfferSectionHandler<?> handler = handlerFactory.getHandler(request.getSection());

        // Convert sectionData to specific DTO class
        Object sectionDto = objectMapper.convertValue(
                request.getSectionData(),
                handler.getSectionDataClass()
        );

        // Invoke create operation with type-safe handler
        return invokeCreate(handler, request, sectionDto, user);
    }

    @SuppressWarnings("unchecked")
    private <T> SaveOfferDraftResponse invokeCreate(
            OfferSectionHandler<T> handler,
            OfferRequest request,
            Object sectionDto,
            String user) throws JsonProcessingException {

        return handler.handleCreate(request, (T) sectionDto, user);
    }


}
