package com.example.freeMock.OfferEngine.DTO.request.basicDetails;

import com.example.freeMock.OfferEngine.DTO.request.mediaAssetRequest.MediaResponse;
import com.example.freeMock.OfferEngine.Enums.OfferType;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Data;
//import javax.validation.constraints.NotNull;

import javax.validation.Valid;
import javax.validation.constraints.*;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Size;
import java.util.Date;
import java.util.List;


//public class BaseBasicDetailsRequest {

//    private Boolean showBanner;
//    private MediaSectionData media;
//}


/**
 * Base request for all offer types (PROMO, INSTANT_DISCOUNT).
 * Subclasses can extend to add type-specific fields.
 */
@Data
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "offerType",
        visible = true
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = PromoBasicDetailsRequest.class, name = "PROMO"),
        @JsonSubTypes.Type(value = InstantDiscountBasicDetailsRequest.class, name = "INSTANT_DISCOUNT")
})
public class BasicDetailsRequest {

    @NotBlank(message = "Entity code is required")
    @Size(max = 64, message = "Entity code must not exceed 64 characters")
    private String entityCode;

    @javax.validation.constraints.NotNull(message = "Offer type is required")
    private OfferType offerType;

    @NotBlank(message = "Offer title is required")
    @Size(min = 3, max = 200, message = "Offer title must be between 3 and 200 characters")
    private String offerTitle;

    @NotBlank(message = "Offer description is required")
    @Size(min = 10, max = 1000, message = "Offer description must be between 10 and 1000 characters")
    private String offerDescription;

    @javax.validation.constraints.NotNull(message = "Start date is required")
    private Date startDate;

    @NotNull(message = "End date is required")
    private Date endDate;

    @NotEmpty(message = "At least one term and condition is required")
    @Size(max = 10, message = "Maximum 10 terms and conditions allowed")
    private List<@NotBlank(message = "Term cannot be blank") String> termsAndConditions;

    @Valid
    private MediaResponse media;

 }
