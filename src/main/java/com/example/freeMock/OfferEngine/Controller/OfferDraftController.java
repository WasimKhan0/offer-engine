package com.example.freeMock.OfferEngine.Controller;

import com.example.freeMock.OfferEngine.DTO.request.basicDetails.BasicDetailsRequest;
import com.example.freeMock.OfferEngine.DTO.response.SaveOfferDraftResponse;
import com.example.freeMock.OfferEngine.service.OfferCreationService;
import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

import static com.example.freeMock.OfferEngine.constants.RestURIConstants.BASE_URI;
import static com.example.freeMock.OfferEngine.constants.RestURIConstants.CREATE_BASIC_DETAILS;

@Slf4j
@RestController
@RequestMapping(BASE_URI)
@RequiredArgsConstructor
public class OfferDraftController {
    private final OfferCreationService offerCreationService;

    /**
     * Creates basic details for a new offer.
     * Accepts both PROMO and INSTANT_DISCOUNT via polymorphic deserialization.
     */
    @PostMapping(CREATE_BASIC_DETAILS)
    public ResponseEntity<SaveOfferDraftResponse> createBasicDetails(
            @Valid @RequestBody BasicDetailsRequest request,
            @RequestHeader("user") String user) throws JsonProcessingException {

        log.info("Received request - Type: {}, Class: {}",
                request.getOfferType(),
                request.getClass().getSimpleName());

        SaveOfferDraftResponse response = offerCreationService.createBasicDetails(request, user);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


}
