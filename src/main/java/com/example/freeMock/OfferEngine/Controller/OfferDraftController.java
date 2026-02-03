package com.example.freeMock.OfferEngine.Controller;

import com.example.freeMock.OfferEngine.DTO.request.CreateBasicDetailsRequest;
import com.example.freeMock.OfferEngine.DTO.response.SaveOfferDraftResponse;
import com.example.freeMock.OfferEngine.Enums.OfferErrorCode;
import com.example.freeMock.OfferEngine.Enums.OfferSection;
import com.example.freeMock.OfferEngine.exceptions.BusinessException;
import com.example.freeMock.OfferEngine.service.OfferCreationService;
import com.example.freeMock.OfferEngine.service.OfferPublishService;
import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

import static com.example.freeMock.OfferEngine.constants.RestURIConstants.*;

@RestController
@RequestMapping(BASE_URI)
@RequiredArgsConstructor
public class OfferDraftController {

    private final OfferCreationService offerCreationService;
    private OfferPublishService offerPublishService;
//    private final OfferRequestValidator requestValidator;



    @PostMapping(CREATE_BASIC_DETAILS)
    public ResponseEntity<?> createOffer(
             @Valid @RequestBody CreateBasicDetailsRequest request,
            @RequestHeader("user") String user) throws JsonProcessingException {


        SaveOfferDraftResponse response = offerCreationService.createOfferSection(request, user);
        return ResponseEntity.ok(response);
    }


}
