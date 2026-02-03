package com.example.freeMock.OfferEngine.model;

import com.example.freeMock.OfferEngine.DTO.request.mediaAssetRequest.MediaSectionData;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class OfferMetadata {

    private String description;
    private List<String> termsAndConditions;

    private Boolean showBanner;

    private MediaSectionData media;

}
