package com.example.freeMock.OfferEngine.DTO.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PublishOfferRequest {

    @NonNull
    private String offerId;

    @NonNull
    private String merchantId;
}