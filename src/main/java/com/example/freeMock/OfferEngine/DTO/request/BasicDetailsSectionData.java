package com.example.freeMock.OfferEngine.DTO.request;

import com.example.freeMock.OfferEngine.DTO.request.mediaAssetRequest.MediaSectionData;
import com.sun.istack.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.Date;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BasicDetailsSectionData {
    private String ownerEntity;
    private String offerTitle;
    private String offerDescription;
    private String offerCode;

    //todo: custom error message if null and enum vallidatorss
    @NotNull
    private Date startDate;

    @NotNull
    private Date endDate;

    private List<String> termsAndConditions;
//    private Boolean showBanner;

    private MediaSectionData media;

}
