package com.example.freeMock.OfferEngine.Entity;

import com.example.freeMock.OfferEngine.Enums.MediaStatus;
import com.example.freeMock.OfferEngine.Enums.MediaType;
import lombok.*;

import javax.persistence.*;

@Entity
@Table(name = "offer_media_assets")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OfferMediaAsset extends BaseEntity {
    @Column(name = "media_id", length = 64, nullable = false, unique = true)
    private String mediaId;


    @Column(name = "entity_code", length = 64, nullable = false)
    private String entityCode;

    @Enumerated(EnumType.STRING)
    @Column(name = "media_type", nullable = false, length = 20)
    private MediaType mediaType;

    @Column(name = "media_url", nullable = false, length = 512)
    private String mediaUrl;


    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private MediaStatus status;

    @Lob
    @Column(name = "metadata", columnDefinition = "TEXT")
    private String metadata; // JSON: dimensions, aspect ratio, theme, file size, etc.

}
