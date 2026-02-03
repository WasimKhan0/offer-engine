package com.example.freeMock.OfferEngine.Entity;

import com.example.freeMock.OfferEngine.Enums.OfferStatus;
import com.example.freeMock.OfferEngine.Enums.OfferType;
import lombok.*;

import javax.persistence.*;

@Entity
@Table(name = "offer")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Offer extends BaseEntity {

    @Column(name = "offer_id", length = 64)
    private String offerId;

    private String title;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private OfferType type;

    //todo: unique
    private String code;

    @Enumerated(EnumType.STRING)
    private OfferStatus status;

    @Column(name = "owner_entity", length = 64)
    private String ownerEntity;

    private String metadata;

}
