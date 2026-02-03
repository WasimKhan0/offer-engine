package com.example.freeMock.OfferEngine.Entity;

import com.example.freeMock.OfferEngine.Enums.OfferMediaType;
import lombok.*;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name = "offer_media_assets")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OfferMediaAssets extends BaseEntity {
    @Column(name = "media_id", length = 64)
    private String mediaId;

    @Column(name = "entity_code", length = 64)
    private String entityCode;

    @Column(name = "media_type", length = 64)
    private OfferMediaType mediaType;

    @Column(name = "media_url")
    private String mediaUrl;

    private String status;
    private String metadata;
}
