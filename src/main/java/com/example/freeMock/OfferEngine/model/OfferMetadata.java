package com.example.freeMock.OfferEngine.model;

import com.example.freeMock.OfferEngine.DTO.request.mediaAssetRequest.MediaResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@Builder
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OfferMetadata {
    private String description;
    private List<String> termsAndConditions;
    private MediaResponse media;
}