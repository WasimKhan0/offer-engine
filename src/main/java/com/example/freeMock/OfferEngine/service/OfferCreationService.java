package com.example.freeMock.OfferEngine.service;

import com.example.freeMock.OfferEngine.DTO.request.basicDetails.BasicDetailsRequest;
import com.example.freeMock.OfferEngine.DTO.request.basicDetails.InstantDiscountBasicDetailsRequest;
import com.example.freeMock.OfferEngine.DTO.request.basicDetails.PromoBasicDetailsRequest;
import com.example.freeMock.OfferEngine.DTO.request.mediaAssetRequest.MediaResponse;
import com.example.freeMock.OfferEngine.DTO.response.SaveOfferDraftResponse;
import com.example.freeMock.OfferEngine.Entity.Offer;
import com.example.freeMock.OfferEngine.Enums.OfferErrorCode;
import com.example.freeMock.OfferEngine.dao.OfferDao;
import com.example.freeMock.OfferEngine.exceptions.BusinessException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import javax.transaction.Transactional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class OfferCreationService {

    //    private final OfferSectionHandlerFactory handlerFactory;
    private final ObjectMapper objectMapper;

    private final MediaAssetService mediaAssetService;

    private final OfferCreationValidator offerValidator;
    private final OfferBuilderUtil offerBuilderUtil;
    private final OfferDao offerDao;


    @Transactional
    public SaveOfferDraftResponse createBasicDetails(BasicDetailsRequest request, String user) throws JsonProcessingException {

        log.info("Handling basic details creation for offer type: {}", request.getOfferType());

        // 1. Validate request
        offerValidator.validateBasicDetails(request);

        // 2. Generate offer ID
        String offerId = offerBuilderUtil.generateOfferId(request.getOfferType().toString(), UUID.randomUUID().toString());

        // 3. Determine offer code
        String offerCode = determineOfferCode(request,offerId);

        // 4. Save/reuse media assets and get references
        MediaResponse mediaWithIds = null;
        if (!ObjectUtils.isEmpty(request.getMedia())) {
            mediaWithIds = mediaAssetService.saveOrReuseMediaAssets(
                    request.getEntityCode(),
                    request.getMedia(),
                    user
            );
            log.info("Processed media assets for offer");
        }

        // 5. Build offer with media references
        Offer offer = offerBuilderUtil.buildOffer(request, mediaWithIds, user, offerId, offerCode);

        // 5. Save offer to database
        offerDao.save(offer);




        // 7. Build response
        return offerBuilderUtil.buildBasicDetailsResponse(offer);
    }

    private String determineOfferCode(BasicDetailsRequest request, String offerId) {
        String offerCode;

        if (request instanceof PromoBasicDetailsRequest) {
             PromoBasicDetailsRequest promoRequest = (PromoBasicDetailsRequest) request;
            offerCode = promoRequest.getOfferCode();

            if (!StringUtils.hasText(offerCode)) {
                throw new BusinessException(
                        OfferErrorCode.BASIC_DETAILS_MISSING_CODE.code(),
                        "Offer code is required for PROMO offers",
                        "Please provide a valid offer code"
                );

            }

            log.debug("Using user-provided PROMO code: {}", offerCode);

        } else if (request instanceof InstantDiscountBasicDetailsRequest) {
            // For INSTANT_DISCOUNT: Generate system code
            offerCode = UUID.randomUUID().toString();

            if (!StringUtils.hasText(offerCode)) {
                throw new BusinessException(
                        OfferErrorCode.OFFER_CODE_GENERATION_FAILED.code(),
                        "Failed to generate offer code for INSTANT_DISCOUNT",
                        "Unable to generate offer code. Please try again."
                );
            }

            log.debug("Generated INSTANT_DISCOUNT code: {}", offerCode);

        } else {
            throw new IllegalArgumentException("Unsupported offer type: " + request.getOfferType());
        }

        return offerCode;
    }
}