package com.example.freeMock.OfferEngine.DTO.request.mediaAssetRequest;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.Valid;

@Data
@Builder
public class MediaResponse {
    @Valid
    @JsonProperty("logo")
    private MediaResponse.MediaReference logo;

    @Valid
    @JsonProperty("banners")
    private MediaResponse.MediaReference banners;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class MediaReference {
        @org.hibernate.validator.constraints.URL(message = "Invalid URL format")
        private String url;
        private String mediaId;
    }
}
