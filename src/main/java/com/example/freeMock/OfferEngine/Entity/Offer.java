package com.example.freeMock.OfferEngine.Entity;

import com.example.freeMock.OfferEngine.Enums.OfferStatus;
import com.example.freeMock.OfferEngine.Enums.OfferType;
import lombok.*;

import javax.persistence.*;
import java.util.Date;

@Data
@Entity
@Table(name = "offers")
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class Offer extends BaseEntity {

    @Column(name = "offer_id", length = 64)
    private String offerId;

    @Column(name = "title", nullable = false, length = 200)
    private String title;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private OfferType type;

    @Column(name = "code", unique = true, nullable = false, length = 50)
    private String code;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private OfferStatus status;

    @Column(name = "owner_entity", length = 64)
    private String ownerEntity;

    @Lob
    @Column(name = "metadata", columnDefinition = "TEXT")
    private String metadata;// Stores: description, termsAndConditions, media

    @Column(name = "start_time", nullable = false)
    private Date startTime;

    @Column(name = "end_time", nullable = false)
    private Date endTime;

    @Version
    @Column(name = "version")
    private Integer version;

}
