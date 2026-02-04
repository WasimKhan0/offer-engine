package com.example.freeMock.OfferEngine.DTO.request.basicDetails;

import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;


/**
 * Extends BasicDetailsRequest with Promo-specific fields
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PromoBasicDetailsRequest extends BasicDetailsRequest {
    @NotBlank(message = "Offer code is required for Promo offers")
    @Size(min = 3, max = 20, message = "Offer code must be between 3 and 20 characters")
    @Pattern(regexp = "^[A-Z0-9]+$", message = "Offer code must contain only uppercase letters and numbers")
    private String offerCode;
}
