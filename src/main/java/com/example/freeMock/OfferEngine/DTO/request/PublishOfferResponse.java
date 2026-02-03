package com.example.freeMock.OfferEngine.DTO.request;

import com.example.freeMock.OfferEngine.DTO.response.SaveOfferDraftResponse;
import com.example.freeMock.OfferEngine.Enums.OfferStatus;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PublishOfferResponse {

    @JsonProperty("offer_id")
    private String offerId;

    private OfferStatus status;

    @JsonProperty("published_at")
    private Date publishedAt;

    private SaveOfferDraftResponse.ErrorResponse error;
}